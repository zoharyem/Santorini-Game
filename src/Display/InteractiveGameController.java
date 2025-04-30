package Display;
import Core.GameEngine;
import Map.*;
import Actions.*;
import GodCards.*;
import Player.*;

import javax.swing.*;
import java.util.*;

/**
 * Enhanced GameController that uses InteractiveGameDisplay for user interaction
 * and supports an initial worker placement phase.
 */
public class InteractiveGameController implements InteractiveGameDisplay.ActionSelectionCallback {
    private GameEngine gameEngine;
    private InteractiveGameDisplay gameDisplay;
    private Player currentPlayer;
    private boolean waitingForMove = true;
    private boolean turnInProgress = false;

    // Worker placement phase tracking
    private boolean workerPlacementPhase = false;
    private int currentWorkerIndex = 0;

    // Interface for turn end notification
    public interface TurnEndListener {
        void onTurnEnd();
    }

    private TurnEndListener turnEndListener;

    /**
     * Constructor for InteractiveGameController
     * @param gameEngine The game engine that handles game logic
     */
    public InteractiveGameController(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.currentPlayer = gameEngine.getPlayers().get(0);
        initializeDisplay();
    }

    /**
     * Initialize the interactive game display
     */
    private void initializeDisplay() {
        // Extract players and game map from the game engine
        ArrayList<Player> players = gameEngine.getPlayers();
        GameMap gameMap = gameEngine.getGameMap();

        // Create the interactive game display
        gameDisplay = new InteractiveGameDisplay(gameMap, players);
        gameDisplay.setActionSelectionCallback(this);

        // Set up initial UI state
        gameDisplay.setCurrentPlayer(currentPlayer);
    }

    /**
     * Start the worker placement phase
     * @param player The player who is placing a worker
     * @param workerIndex Index of the worker to place (0 or 1)
     */
    public void startWorkerPlacementPhase(Player player, int workerIndex) {
        this.currentPlayer = player;
        this.currentWorkerIndex = workerIndex;
        this.workerPlacementPhase = true;
        this.turnInProgress = true;

        gameDisplay.setCurrentPlayer(player);
        gameDisplay.setStatusMessage("Player " + (gameEngine.getPlayers().indexOf(player) + 1) +
                ": Place worker " + (workerIndex + 1));

        // Show all valid placement locations
        List<Location> validPlacements = getValidWorkerPlacements();
        gameDisplay.setValidPlacements(validPlacements);

        updateDisplay();
    }

    /**
     * Get all valid locations for worker placement
     * @return List of valid placement locations
     */
    private List<Location> getValidWorkerPlacements() {
        List<Location> validLocations = new ArrayList<>();
        GameMap gameMap = gameEngine.getGameMap();

        // All locations without a worker are valid for placement
        for (int x = 0; x < gameMap.getMap().length; x++) {
            for (int y = 0; y < gameMap.getMap()[0].length; y++) {
                Location location = gameMap.getLocation(x, y);
                if (!gameMap.locationHasWorker(location)) {
                    validLocations.add(location);
                }
            }
        }

        return validLocations;
    }

    /**
     * Start a player's regular turn
     * @param player The player whose turn is starting
     */
    public void startPlayerTurn(Player player) {
        this.currentPlayer = player;
        this.waitingForMove = true;
        this.turnInProgress = true;
        this.workerPlacementPhase = false;

        gameDisplay.setCurrentPlayer(player);
        gameDisplay.setStatusMessage("Select a worker to move");
        updateDisplay();
    }

    /**
     * End the current player's turn
     */
    public void endPlayerTurn() {
        this.turnInProgress = false;
        gameDisplay.clearSelections();
        updateDisplay();

        // Notify turn end listener if set
        if (turnEndListener != null) {
            turnEndListener.onTurnEnd();
        }
    }

    /**
     * Update the display to show the current game state
     */
    public void updateDisplay() {
        gameDisplay.refresh();
    }

    /**
     * Set the current active player in the display
     * @param player The player who is currently active
     */
    public void setCurrentPlayer(Player player) {
        this.currentPlayer = player;
        gameDisplay.setCurrentPlayer(player);
    }

    /**
     * Set the turn end listener
     * @param listener The listener to call when a turn ends
     */
    public void setTurnEndListener(TurnEndListener listener) {
        this.turnEndListener = listener;
    }

    /**
     * Callback when a player selects an action
     * @param worker The worker that will perform the action
     * @param location The location for the action
     * @param actionType The type of action to perform
     */
    @Override
    public void onActionSelected(Worker worker, Location location, ActionFunctionality actionType) {
        if (!turnInProgress) {
            return;
        }

        // Handle worker placement phase
        if (workerPlacementPhase) {
            if (location != null) {
                handleWorkerPlacement(location);
                return;
            }
        }

        // Regular game phase

        // Worker selection phase
        if (worker != null && location == null && actionType == null) {
            // Player selected a worker
            handleWorkerSelection(worker);
        }
        // Move action phase
        else if (worker != null && location != null && actionType == ActionFunctionality.MOVE) {
            // Player selected a move location
            handleMoveAction(worker, location);
        }
        // Build action phase
        else if (worker != null && location != null && actionType == ActionFunctionality.BUILD) {
            // Player selected a build location
            handleBuildAction(worker, location);
        }
    }

    /**
     * Handle worker placement during setup phase
     * @param location The location to place the worker
     */
    private void handleWorkerPlacement(Location location) {
        // Get the worker to place
        Worker worker = currentPlayer.getWorkers().get(currentWorkerIndex);

        // Place the worker
        gameEngine.getGameMap().addWorker(worker, location);
        System.out.println("Placed worker " + (currentWorkerIndex + 1) + " for player " +
                (gameEngine.getPlayers().indexOf(currentPlayer) + 1) +
                " at " + location);

        // Clear selections and end turn
        gameDisplay.clearSelections();
        updateDisplay();
        endPlayerTurn();
    }

    /**
     * Handle worker selection
     * @param worker The selected worker
     */
    private void handleWorkerSelection(Worker worker) {
        // If waiting for move, show valid move locations
        if (waitingForMove) {
            List<Location> validMoveLocations = getValidMoveLocations(worker);
            gameDisplay.setValidMoveLocations(worker, validMoveLocations);
            gameDisplay.setStatusMessage("Select a destination to move to");
        }
        // If waiting for build, show valid build locations
        else {
            List<Location> validBuildLocations = getValidBuildLocations(worker);
            gameDisplay.setValidBuildLocations(worker, validBuildLocations);
            gameDisplay.setStatusMessage("Select a location to build on");
        }
    }

    /**
     * Handle move action
     * @param worker The worker to move
     * @param location The location to move to
     */
    private void handleMoveAction(Worker worker, Location location) {
        // Get current location before moving
        Location previousLocation = gameEngine.getGameMap().getWorkerLocation(worker);

        // Execute the move
        gameEngine.getGameMap().moveWorker(worker, location);
        currentPlayer.setHasMoved(true);

        // Check for win condition - player moved to level 3
        if (checkWinCondition(worker, previousLocation, location)) {
            // Handle win
            JOptionPane.showMessageDialog(gameDisplay,
                    "Player " + (gameEngine.getPlayers().indexOf(currentPlayer) + 1) + " wins by moving to level 3!",
                    "Game Over", JOptionPane.INFORMATION_MESSAGE);

            // End game by removing other player
            for (Player player : gameEngine.getPlayers()) {
                if (player != currentPlayer) {
                    gameEngine.removePlayer(player);
                }
            }

            // End turn
            gameDisplay.clearSelections();
            updateDisplay();
            endPlayerTurn();
            return;
        }

        // Update display
        waitingForMove = false;
        gameDisplay.clearSelections();
        updateDisplay();

        // Show valid build locations for the moved worker
        List<Location> validBuildLocations = getValidBuildLocations(worker);
        gameDisplay.setValidBuildLocations(worker, validBuildLocations);
        gameDisplay.setStatusMessage("Select a location to build on");
    }

    /**
     * Check if player won by moving to level 3
     * @param worker Worker that moved
     * @param previousLocation Where worker moved from
     * @param newLocation Where worker moved to
     * @return true if player won
     */
    private boolean checkWinCondition(Worker worker, Location previousLocation, Location newLocation) {
        GameMap gameMap = gameEngine.getGameMap();

        // Check if the new location has a building of level 3
        if (gameMap.locationHasBuilding(newLocation)) {
            Building building = gameMap.getBuildingAtLocation(newLocation);
            if (building != null && building.getLevel() == 3) {
                // Check if the worker moved up from a lower level
                if (gameMap.locationHasBuilding(previousLocation)) {
                    Building previousBuilding = gameMap.getBuildingAtLocation(previousLocation);
                    if (previousBuilding == null || previousBuilding.getLevel() < 3) {
                        return true; // Moving up to level 3 is a win
                    }
                } else {
                    return true; // Moving from ground to level 3 is definitely a win
                }
            }
        }

        return false;
    }

    /**
     * Handle build action
     * @param worker The worker that will build
     * @param location The location to build on
     */
    private void handleBuildAction(Worker worker, Location location) {
        GameMap gameMap = gameEngine.getGameMap();

        // First check if there's a level 3 building - can build dome on it
        boolean buildDome = false;
        if (gameMap.locationHasBuilding(location)) {
            Building building = gameMap.getBuildingAtLocation(location);
            if (building != null && building.getLevel() == 3 && !building.getHasDome()) {
                buildDome = true;
            }
        }

        // Build dome or regular building based on the check
        if (buildDome) {
            System.out.println("Building dome at " + location);
            gameMap.buildDome(location);
        } else {
            System.out.println("Building level at " + location);
            gameMap.buildBuilding(location);
        }

        currentPlayer.setHasBuilt(true);

        // Update display and end turn
        gameDisplay.clearSelections();
        updateDisplay();
        endPlayerTurn();
    }

    /**
     * Get valid move locations for a worker
     * @param worker The worker to get moves for
     * @return List of valid move locations
     */
    private List<Location> getValidMoveLocations(Worker worker) {
        List<Location> validLocations = new ArrayList<>();
        GameMap gameMap = gameEngine.getGameMap();

        for (Location location : gameMap.getAdjacentLocations(gameMap.getWorkerLocation(worker))) {
            if (gameMap.canMoveToLocation(worker, location)) {
                validLocations.add(location);
            }
        }

        return validLocations;
    }

    /**
     * Get valid build locations for a worker
     * @param worker The worker to get build locations for
     * @return List of valid build locations
     */
    private List<Location> getValidBuildLocations(Worker worker) {
        List<Location> validLocations = new ArrayList<>();
        GameMap gameMap = gameEngine.getGameMap();

        for (Location location : gameMap.getAdjacentLocations(gameMap.getWorkerLocation(worker))) {
            if (gameMap.canBuildBuildingAtLocation(location) || gameMap.canBuildDomeAtLocation(location)) {
                validLocations.add(location);
            }
        }

        return validLocations;
    }
}