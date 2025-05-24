package Display;

import Actions.ActionFunctionality;
import GodCards.GodCard;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import Map.Building;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;
import PlayerResources.ResourceManager;

/**
 * Enhanced version of GameDisplay with interactive controls
 * Allows players to select workers and actions by clicking
 * <p>
 * NOTE: This class contains methods generated with assistance from Claude AI
 * as part of FIT3077 Sprint 2 for Team Hermes (CL_Tuesday04pm_Team062).
 * AI-assisted methods are individually marked with comments.
 */
public class InteractiveGameDisplay extends JFrame {
    private GameMap gameMap;
    private UndoHandler undoCallback;
    private ArrayList<Player> players;
    private Player currentPlayer;
    private int tileSize = 80; // Size of each tile in pixels
    private int boardWidth; // Size of the board in tiles
    private int boardHeight;
    private JButton undoButton;
    private JLabel resourceCounter;
    private ResourceManager resourceManager = ResourceManager.getInstance(players);
    // Selected elements and valid actions
    private Worker selectedWorker;
    private List<Location> validMoveLocations;
    private List<Location> validBuildLocations;

    // Callback for action selection
    private ActionSelectionCallback actionCallback;

    // Images
    private BufferedImage level1Image;
    private BufferedImage level2Image;
    private BufferedImage level3Image;
    private BufferedImage domeImage;
    private BufferedImage[] workerImages;

    // UI Components
    private GamePanel gamePanel;
    private JPanel infoPanel;
    private JLabel currentPlayerLabel;
    private JTextArea godCardInfoArea;
    private JLabel statusLabel;
    private JScrollPane scrollPane;

    /**
     * Interface for action selection callback
     */
    public interface ActionSelectionCallback {
        void onActionSelected(Worker worker, Location location, ActionFunctionality actionType);
    }

    /**
     * An interface which is used to implement "undo".
     * Allows this {@link InteractiveGameDisplay} to notify it's {@link InteractiveGameController}
     * that the user has clicker the {@link #undoButton}.
     */
    public interface UndoHandler {
        void onUndoClicked();
    }

    /**
     * Constructor for InteractiveGameDisplay
     *
     * @param gameMap The game map to display
     * @param players List of players in the game
     */
    public InteractiveGameDisplay(GameMap gameMap, ArrayList<Player> players) {
        this.gameMap = gameMap;
        this.players = players;
        this.currentPlayer = players.get(0); // Default to first player
        this.boardHeight = gameMap.getHeight();
        this.boardWidth = gameMap.getWidth();
        this.validMoveLocations = new ArrayList<>();
        this.validBuildLocations = new ArrayList<>();

        loadImages();
        initializeUI();
    }

    /**
     * Set callback for action selection
     *
     * @param callback The callback to invoke when an action is selected
     */
    public void setActionSelectionCallback(ActionSelectionCallback callback) {
        this.actionCallback = callback;
    }

    /**
     * Load all game images from files
     */
    private void loadImages() {
        try {
            // Using the correct path to your resources
            String projectPath = System.getProperty("user.dir");
            String resourcePath = projectPath + "/src/resources/";

            System.out.println("Looking for resources at: " + resourcePath);

            // Load building level images
            level1Image = ImageIO.read(this.getClass().getResourceAsStream("/Level_1-2.png"));
            level2Image = ImageIO.read(this.getClass().getResourceAsStream("/Level_1_2-4.png"));
            level3Image = ImageIO.read(this.getClass().getResourceAsStream("/Level_1_2_3.png"));
            domeImage = ImageIO.read(this.getClass().getResourceAsStream("/Dome.png"));

            // Load worker images
            workerImages = new BufferedImage[3];
            workerImages[0] = ImageIO.read(this.getClass().getResourceAsStream("/WorkerBlue.png"));
            workerImages[1] = ImageIO.read(this.getClass().getResourceAsStream("/WorkerGreen.png"));
            workerImages[2] =
                    ImageIO.read(this.getClass().getResourceAsStream("/WorkerPurple.png"));

            System.out.println("Successfully loaded all images");
        } catch (IOException e) {
            System.err.println("Error loading images: " + e.getMessage());
            e.printStackTrace();

            // Create fallback images if loading fails
            createFallbackImages();
        }
    }

    /**
     * Create fallback images when resource loading fails
     * <p>
     * NOTE: This method was generated with assistance from Claude AI as part of
     * FIT3077 Sprint 2 for Team Hermes (CL_Tuesday04pm_Team062)
     */
    private void createFallbackImages() {
        try {
            // Create colored rectangles as fallback images
            level1Image = createColoredImage(Color.LIGHT_GRAY);
            level2Image = createColoredImage(Color.GRAY);
            level3Image = createColoredImage(Color.DARK_GRAY);
            domeImage = createColoredImage(new Color(100, 100, 255));

            workerImages = new BufferedImage[3];
            workerImages[0] = createColoredImage(Color.BLUE);
            workerImages[1] = createColoredImage(Color.GREEN);
            workerImages[2] = createColoredImage(Color.MAGENTA);

            System.out.println("Created fallback images");
        } catch (Exception ex) {
            System.err.println("Error creating fallback images: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    /**
     * Create a colored image as a fallback
     */
    private BufferedImage createColoredImage(Color color) {
        BufferedImage img = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        g2d.setColor(color);
        g2d.fillRect(0, 0, 200, 200);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(0, 0, 199, 199);
        g2d.dispose();
        return img;
    }

    /**
     * Initialize the UI components
     */
    private void initializeUI() {
        setTitle("Santorini");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main game panel (board)
        gamePanel = new GamePanel();

        // Player info panel
        infoPanel = createInfoPanel();

        // Layout
        setLayout(new BorderLayout());
        add(gamePanel, BorderLayout.CENTER);
        add(infoPanel, BorderLayout.EAST);

        // Set window size
        int windowWidth = boardWidth * tileSize + 300; // 300px for info panel
        int windowHeight = boardHeight * tileSize;
        setSize(windowWidth, windowHeight);
        setLocationRelativeTo(null); // Center on screen
        setVisible(true);

        scrollPane.getVerticalScrollBar().setValue(0);
        scrollPane.repaint();
        scrollPane.revalidate();
    }

    /**
     * Create the player information panel
     *
     * @return JPanel containing player information
     */
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(300, boardHeight * tileSize));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Current player label
        currentPlayerLabel = new JLabel("Current Player: Player 1");
        currentPlayerLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // Status label
        statusLabel = new JLabel("Place your worker");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // God card information
        JLabel godCardLabel = new JLabel("God Card:");
        godCardLabel.setFont(new Font("Arial", Font.BOLD, 14));
        godCardLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        godCardInfoArea = new JTextArea(10, 25);
        godCardInfoArea.setEditable(false);
        godCardInfoArea.setLineWrap(true);
        godCardInfoArea.setWrapStyleWord(true);
        godCardInfoArea.setFont(new Font("Arial", Font.PLAIN, 14));
        godCardInfoArea.setAlignmentX(Component.LEFT_ALIGNMENT);
        godCardInfoArea.setSelectionStart(0);
        godCardInfoArea.setSelectionEnd(0);

        scrollPane = new JScrollPane(godCardInfoArea);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);


        // Game instructions
        JLabel instructionsLabel = new JLabel("How to Play:");
        instructionsLabel.setFont(new Font("Arial", Font.BOLD, 14));
        instructionsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea instructionsArea = new JTextArea(
                "1. Setup: Take turns placing your workers\n" +
                        "2. Game: On your turn:\n" +
                        "   - Click on your worker to select it\n" +
                        "   - Click on a highlighted tile to move\n" +
                        "   - Click on a highlighted tile to build\n" +
                        "3. Goal: Win by moving up to level 3"
        );
        instructionsArea.setEditable(false);
        instructionsArea.setLineWrap(true);
        instructionsArea.setWrapStyleWord(true);
        instructionsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        instructionsArea.setBackground(panel.getBackground());
        instructionsArea.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Spacers and components
        panel.add(currentPlayerLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(statusLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(godCardLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(scrollPane);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(instructionsLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(instructionsArea);

        // Initial update of god card info
        updateGodCardInfo();

        // Creating the counter for the resources.
        resourceCounter = new JLabel("Resources: ");
        resourceCounter.setFont(new Font("Arial", Font.BOLD, 14));
        resourceCounter.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(resourceCounter);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        updateResourceInfo();

        // Creating the "undo" button
        JButton undoButton = new JButton("Undo");
        undoButton.setEnabled(false);
        undoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (undoCallback != null) {
                    undoCallback.onUndoClicked();
                }
            }
        });

        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(undoButton);
        this.undoButton = undoButton;

        return panel;
    }

    /**
     * Update the god card information display
     * I acknowledge the use of Microsoft Copilot to help find a way for a scrollable text area
     * to default to being scrolled up. I inputted the prompt: “Java Swing scrollable how to
     * scroll to top programmatically”. From its response, I took the relevant methods to call
     * for the text field and their required parameters to set the scroll to the top.
     */
    private void updateGodCardInfo() {
        GodCard godCard = currentPlayer.getGodCard();
        if (godCard != null) {
            StringBuilder info = new StringBuilder();
            info.append(godCard.getName()).append("\n\n");
            info.append("Power: ").append(godCard.getPowerDescription());
            godCardInfoArea.setText(info.toString());
            //the following two lines were generated with the aid of Microsoft Copilot. Copilot
            // was used to help find a solution for the text field not defaulting to scrolling to
            // the top.
            godCardInfoArea.setCaretPosition(0);
            godCardInfoArea.scrollRectToVisible(new Rectangle());

        } else {
            godCardInfoArea.setText("No God Card assigned");
            //the following two lines were generated with the aid of Microsoft Copilot. Copilot
            // was used to help find a solution for the text field not defaulting to scrolling to
            // the top.
            godCardInfoArea.setCaretPosition(0);
            godCardInfoArea.scrollRectToVisible(new Rectangle());

        }
    }

    /**
     * A function created to update the number of resources allocated to a Player.
     */
    private void updateResourceInfo() {
        int resources = this.resourceManager.getResources(this.currentPlayer);
        StringBuilder info = new StringBuilder();
        info.append("Resources: " + resources);
        resourceCounter.setText(info.toString());
    }

    /**
     * Set a status message to display to the user
     *
     * @param message The message to display
     */
    public void setStatusMessage(String message) {
        statusLabel.setText(message);
        repaint();
    }

    /**
     * Set the current active player and update UI
     *
     * @param player The player who is now active
     */
    public void setCurrentPlayer(Player player) {
        this.currentPlayer = player;
        int playerIndex = player.getPlayerNumber();
        currentPlayerLabel.setText("Current Player: Player " + (playerIndex));
        currentPlayerLabel.setForeground(getPlayerColor(playerIndex - 1));
        statusLabel.setText("Select a worker to move");

        // Clear selections
        selectedWorker = null;
        validMoveLocations.clear();
        validBuildLocations.clear();
        gamePanel.setSkipHighlightWorker(null);

        updateGodCardInfo();
        updateResourceInfo();
        repaint();
    }

    /**
     * Set valid placement locations for worker setup
     *
     * @param locations List of valid locations for worker placement
     */
    public void setValidPlacements(List<Location> locations) {
        this.selectedWorker = null;
        this.validMoveLocations = new ArrayList<>(locations);
        this.validBuildLocations.clear();
        gamePanel.setSkipHighlightWorker(null);
        repaint();
    }

    /**
     * Set valid move locations for the selected worker
     *
     * @param worker    The selected worker
     * @param locations List of valid locations to move to
     */
    public void setValidMoveLocations(Worker worker, List<Location> locations) {
        this.selectedWorker = worker;
        this.validMoveLocations = locations;
        this.validBuildLocations.clear();
        gamePanel.setSkipHighlightWorker(null);
        repaint();
    }

    /**
     * Set valid build locations for the selected worker
     *
     * @param worker    The selected worker
     * @param locations List of valid locations to build on
     */
    public void setValidBuildLocations(Worker worker, List<Location> locations) {
        this.selectedWorker = worker;
        this.validMoveLocations.clear();
        this.validBuildLocations = locations;
        gamePanel.setSkipHighlightWorker(null);
        repaint();
    }

    /**
     * Highlights a worker to indicate it can be clicked to skip using a god power
     *
     * @param worker The worker that can be clicked to skip
     */
    public void highlightWorkerForSkip(Worker worker) {
        this.selectedWorker = worker;
        Location workerLocation = gameMap.getWorkerLocation(worker);

        if (workerLocation != null) {
            // We'll use a special highlight for the skip option
            // This will be drawn in the GamePanel class
            gamePanel.setSkipHighlightWorker(worker);
            setStatusMessage("Click the highlighted worker to skip using god power");
            repaint();
        }
    }

    /**
     * Clear all selections
     */
    public void clearSelections() {
        selectedWorker = null;
        validMoveLocations.clear();
        validBuildLocations.clear();
        gamePanel.setSkipHighlightWorker(null);
        repaint();
    }

    /**
     * Get color based on player index
     *
     * @param playerIndex The index of the player
     * @return Color associated with that player
     */
    private Color getPlayerColor(int playerIndex) {
        switch (playerIndex) {
            case 0:
                return Color.BLUE;
            case 1:
                return Color.GREEN;
            default:
                return Color.MAGENTA;
        }
    }

    /**
     * Inner class that handles rendering the game board and user interaction
     */
    private class GamePanel extends JPanel implements MouseListener {
        // Add this field to track the worker that can be clicked to skip
        private Worker skipHighlightWorker = null;
        private int tileHeight;
        private int tileWidth;

        public GamePanel() {
            //setPreferredSize(new Dimension(boardSize * tileSize, boardSize * tileSize));
            setBackground(new Color(200, 230, 255)); // Light blue background
            addMouseListener(this);
        }

        /**
         * Set the worker that can be clicked to skip using a god power
         *
         * @param worker The worker to highlight for skipping
         */
        public void setSkipHighlightWorker(Worker worker) {
            this.skipHighlightWorker = worker;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            //set tile size based off available space
            Dimension tileDimension = this.getSize();
            this.tileHeight = tileDimension.height / boardHeight;
            this.tileWidth = tileDimension.width / boardWidth;

            Graphics2D g2d = (Graphics2D) g;

            // Enable anti-aliasing
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // Draw the board
            drawBoard(g2d);

            // Highlight valid move locations
            highlightValidLocations(g2d);

            // Draw buildings
            drawBuildings(g2d);

            // Draw workers
            drawWorkers(g2d);
        }

        /**
         * Draw the game board grid
         *
         * @param g2d Graphics context
         */
        private void drawBoard(Graphics2D g2d) {
            // Draw grid cells
            for (int x = 0; x < boardWidth; x++) {
                for (int y = 0; y < boardHeight; y++) {
                    // Draw cell background
                    g2d.setColor(new Color(230, 240, 255)); // Light blue
                    g2d.fillRect(x * this.tileWidth, y * this.tileHeight, this.tileWidth,
                            this.tileHeight);

                    // Draw cell border
                    g2d.setColor(Color.BLACK);
                    g2d.setStroke(new BasicStroke(1));
                    g2d.drawRect(x * this.tileWidth, y * this.tileHeight, this.tileWidth,
                            this.tileHeight);
                }
            }
        }

        /**
         * Highlight valid move or build locations
         *
         * @param g2d Graphics context
         */
        private void highlightValidLocations(Graphics2D g2d) {
            // Highlight valid move locations
            if (!validMoveLocations.isEmpty()) {
                g2d.setColor(new Color(100, 255, 100, 100)); // Semi-transparent green
                for (Location location : validMoveLocations) {
                    g2d.fillRect(location.getX() * this.tileWidth,
                            location.getY() * this.tileHeight, this.tileWidth, this.tileHeight);
                }
            }

            // Highlight valid build locations
            if (!validBuildLocations.isEmpty()) {
                g2d.setColor(new Color(255, 200, 100, 100)); // Semi-transparent orange
                for (Location location : validBuildLocations) {
                    g2d.fillRect(location.getX() * this.tileWidth,
                            location.getY() * this.tileHeight, this.tileWidth, this.tileHeight);
                }
            }

            // Highlight selected worker
            if (selectedWorker != null) {
                Location workerLocation = gameMap.getWorkerLocation(selectedWorker);
                if (workerLocation != null) {
                    g2d.setColor(new Color(255, 255, 0, 150)); // Semi-transparent yellow
                    g2d.fillRect(workerLocation.getX() * this.tileWidth,
                            workerLocation.getY() * this.tileHeight, this.tileWidth,
                            this.tileHeight);
                }
            }
        }

        /**
         * Draw all buildings on the board
         *
         * @param g2d Graphics context
         */
        private void drawBuildings(Graphics2D g2d) {
            // Iterate through each position on the map
            for (int x = 0; x < boardWidth; x++) {
                for (int y = 0; y < boardHeight; y++) {
                    Location location = gameMap.getLocation(x, y);

                    // Check if there's a building at this location
                    if (gameMap.locationHasBuilding(location)) {
                        Building building = gameMap.getBuildingAtLocation(location);
                        drawBuildingAtLocation(g2d, building, x, y);
                    }
                }
            }
            // Highlight worker that can be clicked to skip god power
            if (skipHighlightWorker != null) {
                Location workerLocation = gameMap.getWorkerLocation(skipHighlightWorker);
                if (workerLocation != null) {
                    g2d.setColor(new Color(255, 50, 50, 150)); // Semi-transparent red
                    g2d.setStroke(new BasicStroke(3));
                    int x = workerLocation.getX() * this.tileWidth;
                    int y = workerLocation.getY() * this.tileHeight;
                    g2d.drawRect(x, y, this.tileWidth, this.tileHeight);

                    // Draw a small "SKIP" label
                    g2d.setColor(Color.WHITE);
                    g2d.setFont(new Font("Arial", Font.BOLD, 12));
                    g2d.drawString("SKIP", x + 5, y + 15);
                }
            }
        }

        /**
         * Draw a specific building at a location
         * <p>
         * NOTE: This method was generated with assistance from Claude AI as part of
         * FIT3077 Sprint 2 for Team Hermes (CL_Tuesday04pm_Team062)
         *
         * @param g2d      Graphics context
         * @param building The building to draw
         * @param x        X coordinate on the grid
         * @param y        Y coordinate on the grid
         */
        private void drawBuildingAtLocation(Graphics2D g2d, Building building, int x, int y) {
            int level = building.getLevel();
            boolean hasDome = building.getHasDome();
            // Calculate position
            int xPos = x * this.tileWidth;
            int yPos = y * this.tileHeight;

            // Draw building levels as stacked elements
            // Important: Draw EVERY level image for buildings, don't use switch/case

            // First level (always draw if building exists with level >= 1)
            if (level >= 1) {
                g2d.drawImage(level1Image, xPos, yPos, this.tileWidth, this.tileHeight, null);
            }

            // Second level (draw if level >= 2)
            if (level >= 2) {
                g2d.drawImage(level2Image, xPos, yPos, this.tileWidth, this.tileHeight, null);
            }

            // Third level (draw if level = 3)
            if (level >= 3) {
                g2d.drawImage(level3Image, xPos, yPos, this.tileWidth, this.tileHeight, null);
            }

            // Draw dome if present (always on top)
            if (hasDome) {
                g2d.drawImage(domeImage, xPos, yPos, this.tileWidth, this.tileHeight, null);
            }
        }

        /**
         * Draw all workers on the board
         *
         * @param g2d Graphics context
         */
        private void drawWorkers(Graphics2D g2d) {
            // For each player
            for (int i = 0; i < players.size(); i++) {
                Player player = players.get(i);

                // For each worker owned by this player
                for (Worker worker : player.getWorkers()) {
                    // Get the worker's location
                    Location location = gameMap.getWorkerLocation(worker);

                    if (location != null) {
                        int x = location.getX();
                        int y = location.getY();

                        // Calculate worker size (60% of tile size)
                        int workerSize = (int) (this.tileWidth * 0.6);
                        int xPos = x * this.tileWidth + (this.tileWidth - workerSize) / 2;
                        int yPos = y * this.tileHeight + (this.tileHeight - workerSize) / 2;

                        // Draw worker image
                        g2d.drawImage(workerImages[i % workerImages.length],
                                xPos, yPos, workerSize, workerSize, null);

                        // Highlight current player's workers
                        if (player == currentPlayer && worker != selectedWorker) {
                            g2d.setColor(new Color(255, 255, 0, 80)); // Very light yellow
                            g2d.fillOval(xPos - 5, yPos - 5, workerSize + 10, workerSize + 10);
                        }
                    }
                }
            }
        }

        //
        // Mouse interaction methods
        //

        @Override
        public void mouseClicked(MouseEvent e) {
            // Convert mouse coordinates to grid coordinates
            int gridX = e.getX() / this.tileWidth;
            int gridY = e.getY() / this.tileHeight;

            // Make sure coordinates are within bounds
            if (gridX >= 0 && gridX < boardWidth && gridY >= 0 && gridY < boardHeight) {
                Location clickedLocation = gameMap.getLocation(gridX, gridY);

                // If valid move locations are displayed (including for worker placement)
                if (!validMoveLocations.isEmpty()) {
                    // Check if clicked on a valid move/placement location
                    for (Location location : validMoveLocations) {
                        if (location.getX() == gridX && location.getY() == gridY) {
                            if (actionCallback != null) {
                                if (selectedWorker != null) {
                                    // Regular move action
                                    actionCallback.onActionSelected(selectedWorker, location,
                                            ActionFunctionality.MOVE);
                                } else {
                                    // Worker placement or other action without selected worker
                                    actionCallback.onActionSelected(null, location, null);
                                }
                            }
                            return;
                        }
                    }
                } else {

                }

                // If valid build locations are displayed
                if (!validBuildLocations.isEmpty()) {
                    // Check if clicked on a valid build location
                    for (Location location : validBuildLocations) {
                        if (location.getX() == gridX && location.getY() == gridY) {
                            if (actionCallback != null && selectedWorker != null) {
                                actionCallback.onActionSelected(selectedWorker, location,
                                        ActionFunctionality.BUILD);
                            }
                            return;
                        }
                    }
                }

                // Check if clicked on the highlighted "skip" worker
                if (skipHighlightWorker != null) {
                    Location skipWorkerLocation = gameMap.getWorkerLocation(skipHighlightWorker);
                    if (skipWorkerLocation != null &&
                            skipWorkerLocation.getX() == gridX &&
                            skipWorkerLocation.getY() == gridY) {
                        if (actionCallback != null) {
                            // Send special "NONE" action type to indicate skipping
                            actionCallback.onActionSelected(skipHighlightWorker, null,
                                    ActionFunctionality.NONE);
                        }
                        return;
                    }
                }

                // If no valid locations are displayed, check if clicked on current player's worker
                if (validMoveLocations.isEmpty() && validBuildLocations.isEmpty()) {
                    if (gameMap.locationHasWorker(clickedLocation)) {
                        // Changed to use getObjectAtLocation from generic ObjectLocationBiMap
                        Worker clickedWorker = gameMap.getWorkerAtLocation(clickedLocation);

                        // Check if the worker belongs to the current player
                        boolean isCurrentPlayerWorker = false;
                        for (Worker worker : currentPlayer.getWorkers()) {
                            if (worker == clickedWorker) {
                                isCurrentPlayerWorker = true;
                                break;
                            }
                        }

                        if (isCurrentPlayerWorker) {
                            // Update selected worker and notify callback
                            if (actionCallback != null) {
                                actionCallback.onActionSelected(clickedWorker, null, null);
                            }
                        }
                    }
                }
            }
        }

        @Override
        public void mousePressed(MouseEvent e) {
        }

        @Override
        public void mouseReleased(MouseEvent e) {
        }

        @Override
        public void mouseEntered(MouseEvent e) {
        }

        @Override
        public void mouseExited(MouseEvent e) {
        }
    }

    /**
     * Refresh the display (call when game state changes)
     */
    public void refresh() {
        gamePanel.repaint();
        this.repaint();
    }

    /**
     * A function used to enable the "undo" button.
     */
    public void enableUndoButton() {
        this.undoButton.setEnabled(true);
    }

    /**
     * A function used to disable the "undo" button.
     */
    public void disableUndoButton() {
        this.undoButton.setEnabled(false);
    }

    /**
     * A function used to set {@link #undoCallback}.
     */
    public void setUndoCallback(UndoHandler undoCallBack) {
        this.undoCallback = undoCallBack;
    }
}