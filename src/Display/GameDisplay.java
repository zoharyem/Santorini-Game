package Display;

import GodCards.Artemis;
import GodCards.Demeter;
import GodCards.GodCard;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import Map.Building;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;

/**
 * GameDisplay class handles all UI rendering for the Santorini game.
 * It displays the game board, buildings, workers, and player information.
 */
public class GameDisplay extends JFrame {
    private GameMap gameMap;
    private ArrayList<Player> players;
    private Player currentPlayer;
    private int tileSize = 80; // Size of each tile in pixels
    private int boardSize; // Size of the board in tiles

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

    /**
     * Constructor for GameDisplay
     *
     * @param gameMap The game map to display
     * @param players List of players in the game
     */
    public GameDisplay(GameMap gameMap, ArrayList<Player> players) {
        this.gameMap = gameMap;
        this.players = players;
        this.currentPlayer = players.get(0); // Default to first player
        this.boardSize = gameMap.getMap().length;

        loadImages();
        initializeUI();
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
            level1Image = ImageIO.read(new File(resourcePath + "Level_1-2.png"));
            level2Image = ImageIO.read(new File(resourcePath + "Level_1_2-4.png"));
            level3Image = ImageIO.read(new File(resourcePath + "Level_1_2_3.png"));
            domeImage = ImageIO.read(new File(resourcePath + "Dome.png"));

            // Load worker images
            workerImages = new BufferedImage[3];
            workerImages[0] = ImageIO.read(new File(resourcePath + "WorkerBlue.png"));
            workerImages[1] = ImageIO.read(new File(resourcePath + "WorkerGreen.png"));
            workerImages[2] = ImageIO.read(new File(resourcePath + "WorkerPurple.png"));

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
        int windowWidth = boardSize * tileSize + 300; // 300px for info panel
        int windowHeight = boardSize * tileSize;
        setSize(windowWidth, windowHeight);
        setLocationRelativeTo(null); // Center on screen
        setVisible(true);
    }

    /**
     * Create the player information panel
     *
     * @return JPanel containing player information
     */
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(300, boardSize * tileSize));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Current player label
        currentPlayerLabel = new JLabel("Current Player: Player 1");
        currentPlayerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        currentPlayerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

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

        JScrollPane scrollPane = new JScrollPane(godCardInfoArea);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Spacers
        panel.add(currentPlayerLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(godCardLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(scrollPane);

        // Initial update of god card info
        updateGodCardInfo();

        return panel;
    }

    /**
     * Update the god card information display
     */
    private void updateGodCardInfo() {
        GodCard godCard = currentPlayer.getGodCard();
        if (godCard != null) {
            StringBuilder info = new StringBuilder();
            info.append(godCard.getName()).append("\n\n");
            info.append("Power: ").append(godCard.getPowerDescription());
            godCardInfoArea.setText(info.toString());
        } else {
            godCardInfoArea.setText("No God Card assigned");
        }
    }

    /**
     * Set the current active player and update UI
     *
     * @param player The player who is now active
     */
    public void setCurrentPlayer(Player player) {
        this.currentPlayer = player;
        int playerIndex = players.indexOf(player);
        currentPlayerLabel.setText("Current Player: Player " + (playerIndex + 1));
        currentPlayerLabel.setForeground(getPlayerColor(playerIndex));
        updateGodCardInfo();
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
     * Inner class that handles rendering the game board
     */
    private class GamePanel extends JPanel {

        public GamePanel() {
            setPreferredSize(new Dimension(boardSize * tileSize, boardSize * tileSize));
            setBackground(new Color(200, 230, 255)); // Light blue background
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            // Enable anti-aliasing
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // Draw the board
            drawBoard(g2d);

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
            // Draw grid lines
            g2d.setColor(Color.BLACK);
            g2d.setStroke(new BasicStroke(1));

            for (int i = 0; i <= boardSize; i++) {
                // Horizontal lines
                g2d.drawLine(0, i * tileSize, boardSize * tileSize, i * tileSize);
                // Vertical lines
                g2d.drawLine(i * tileSize, 0, i * tileSize, boardSize * tileSize);
            }
        }

        /**
         * Draw all buildings on the board
         *
         * @param g2d Graphics context
         */
        private void drawBuildings(Graphics2D g2d) {
            // Iterate through each position on the map
            for (int x = 0; x < boardSize; x++) {
                for (int y = 0; y < boardSize; y++) {
                    Location location = gameMap.getLocation(x, y);

                    // Check if there's a building at this location
                    if (gameMap.locationHasBuilding(location)) {
                        Building building = gameMap.getBuildingAtLocation(location);
                        drawBuildingAtLocation(g2d, building, x, y);
                    }
                }
            }
        }

        /**
         * Draw a specific building at a location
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
            int xPos = x * tileSize;
            int yPos = y * tileSize;

            // Draw each level of the building from the bottom up
            if (level >= 1) {
                // Level 1 - Draw the base level
                g2d.drawImage(level1Image, xPos, yPos, tileSize, tileSize, null);
            }

            if (level >= 2) {
                // Level 2 - Draw the second level
                g2d.drawImage(level2Image, xPos, yPos, tileSize, tileSize, null);
            }

            if (level >= 3) {
                // Level 3 - Draw the third level
                g2d.drawImage(level3Image, xPos, yPos, tileSize, tileSize, null);
            }

            // Draw dome if present
            if (hasDome) {
                g2d.drawImage(domeImage, xPos, yPos, tileSize, tileSize, null);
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
                        int workerSize = (int) (tileSize * 0.6);
                        int xPos = x * tileSize + (tileSize - workerSize) / 2;
                        int yPos = y * tileSize + (tileSize - workerSize) / 2;

                        // Draw worker image
                        g2d.drawImage(workerImages[i % workerImages.length],
                                xPos, yPos, workerSize, workerSize, null);

                        // Highlight current player's workers
                        if (player == currentPlayer) {
                            g2d.setColor(new Color(255, 255, 0, 100)); // Semi-transparent yellow
                            g2d.fillOval(xPos - 5, yPos - 5, workerSize + 10, workerSize + 10);
                        }
                    }
                }
            }
        }
    }

    /**
     * Refresh the display (call when game state changes)
     */
    public void refresh() {
        gamePanel.repaint();
    }

    /**
     * Main method for testing the display
     */
    public static void main(String[] args) {
        // Create a test game map and players
        GameMap gameMap = new GameMap(5, 5);
        ArrayList<Player> players = new ArrayList<>();

        // Create two players
        Player player1 = new Player(1);
        Player player2 = new Player(2);

        // Create workers for each player
        Worker worker1_1 = new Worker();
        Worker worker1_2 = new Worker();
        Worker worker2_1 = new Worker();
        Worker worker2_2 = new Worker();

        // Add workers to players
        player1.addWorker(worker1_1);
        player1.addWorker(worker1_2);
        player2.addWorker(worker2_1);
        player2.addWorker(worker2_2);

        // Add god cards to players
        player1.setGodCard(new Artemis());
        player2.setGodCard(new Demeter());

        // Add players to list
        players.add(player1);
        players.add(player2);

        // Place workers on map
        gameMap.addWorker(worker1_1, gameMap.getLocation(0, 0));
        gameMap.addWorker(worker1_2, gameMap.getLocation(4, 0));
        gameMap.addWorker(worker2_1, gameMap.getLocation(0, 4));
        gameMap.addWorker(worker2_2, gameMap.getLocation(4, 4));

        // Add some buildings for testing
        gameMap.buildBuilding(gameMap.getLocation(2, 2));
        gameMap.buildBuilding(gameMap.getLocation(2, 2));
        gameMap.buildBuilding(gameMap.getLocation(2, 2));

        gameMap.buildBuilding(gameMap.getLocation(1, 1));
        gameMap.buildBuilding(gameMap.getLocation(1, 1));

        gameMap.buildBuilding(gameMap.getLocation(3, 3));
        gameMap.buildDome(gameMap.getLocation(3, 3));

        // Create and show the display
        SwingUtilities.invokeLater(() -> {
            GameDisplay display = new GameDisplay(gameMap, players);
        });
    }
}