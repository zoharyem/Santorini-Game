package Display;

import Actions.*;
import Actions.Action;
import Core.GameEngine;
import GodCards.GodCardManager;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import Map.Building;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;

/**
 * Enhanced GameController that uses InteractiveGameDisplay for user interaction
 * and supports an initial worker placement phase.
 */
public class GameController implements InteractiveGameDisplay.ActionSelectionCallback {
    private GameEngine gameEngine;
    private InteractiveGameDisplay gameDisplay;
    private Player currentPlayer;
    private boolean waitingForMove = true;
    private boolean turnInProgress = false;
    private GodCardManager godCardManager;

    // Worker placement phase tracking
    private boolean workerPlacementPhase = false;
    private int currentWorkerIndex = 0;

    // Track if a god power is currently being used
    private boolean usingGodPower = false;
    private Worker activeWorker = null;

    // Interface for turn end notification
    public interface TurnEndListener {
        void onTurnEnd();
    }

    private TurnEndListener turnEndListener;

    /**
     * Constructor for GameController
     *
     * @param gameEngine The game engine that handles game logic
     */
    public GameController(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.currentPlayer = gameEngine.getPlayers().get(0);
        this.godCardManager = GodCardManager.getInstance();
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
     *
     * @param player      The player who is placing a worker
     * @param workerIndex Index of the worker to place (0 or 1)
     */
    public void startWorkerPlacementPhase(Player player, int workerIndex) {
        this.currentPlayer = player;
        this.currentWorkerIndex = workerIndex;
        this.workerPlacementPhase = true;
        this.turnInProgress = true;
        this.usingGodPower = false;
        this.activeWorker = null;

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
     *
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
     *
     * @param player The player whose turn is starting
     */
    public void startPlayerTurn(Player player) {
        this.currentPlayer = player;
        this.waitingForMove = true;
        this.turnInProgress = true;
        this.workerPlacementPhase = false;
        this.usingGodPower = false;
        this.activeWorker = null;

        // Reset the player's god card - critical for proper god card functionality
        gameEngine.resetGodCard(player);
        player.reset();

        gameDisplay.setCurrentPlayer(player);
        gameDisplay.setStatusMessage("Select a worker to move");
        updateDisplay();
    }

    /**
     * End the current player's turn
     */
    public void endPlayerTurn() {
        this.turnInProgress = false;
        this.usingGodPower = false;
        this.activeWorker = null;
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
     *
     * @param player The player who is currently active
     */
    public void setCurrentPlayer(Player player) {
        this.currentPlayer = player;
        gameDisplay.setCurrentPlayer(player);
    }

    /**
     * Set the turn end listener
     *
     * @param listener The listener to call when a turn ends
     */
    public void setTurnEndListener(TurnEndListener listener) {
        this.turnEndListener = listener;
    }

    /**
     * Callback when a player selects an action
     *
     * @param worker     The worker that will perform the action
     * @param location   The location for the action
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
            // Only allow selecting workers if not using god power
            // or if the worker is the active worker for god power
            if (!usingGodPower || worker == activeWorker) {
                // Player selected a worker
                handleWorkerSelection(worker);
            }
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
        // Special case - skip god power (handle null location with non-null worker)
        else if (worker != null && location == null && actionType == ActionFunctionality.NONE) {
            // Player chose to skip using their god power
            handleSkipGodPower(worker);
        }
    }

    /**
     * Handle worker placement during setup phase
     *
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
     *
     * @param worker The selected worker
     */
    private void handleWorkerSelection(Worker worker) {
        // If using god power, we already have an active worker
        if (usingGodPower) {
            this.activeWorker = worker;
        }

        // If waiting for move, show valid move locations
        if (waitingForMove) {
            List<Location> validMoveLocations = getValidMoveLocations(worker);
            gameDisplay.setValidMoveLocations(worker, validMoveLocations);

            if (usingGodPower) {
                gameDisplay.setStatusMessage(
                        "God Power: Select a destination for extra move (or same worker to skip)");
            } else {
                gameDisplay.setStatusMessage("Select a destination to move to");
            }
        }
        // If waiting for build, show valid build locations
        else {
            List<Location> validBuildLocations = getValidBuildLocations(worker);
            gameDisplay.setValidBuildLocations(worker, validBuildLocations);

            if (usingGodPower) {
                gameDisplay.setStatusMessage(
                        "God Power: Select a location for extra build (or same worker to skip)");
            } else {
                gameDisplay.setStatusMessage("Select a location to build on");
            }
        }
    }

    /**
     * Handle skipping a god power (when player chooses not to use the additional action)
     *
     * @param worker The worker whose god power is being skipped
     */
    private void handleSkipGodPower(Worker worker) {
        if (!usingGodPower) {
            return; // Not in god power mode
        }

        if (waitingForMove) {
            // If skipping an extra move, go to build phase
            usingGodPower = false;
            waitingForMove = false;

            // Show valid build locations for the worker
            List<Location> validBuildLocations = getValidBuildLocations(worker);
            gameDisplay.setValidBuildLocations(worker, validBuildLocations);
            gameDisplay.setStatusMessage("Select a location to build on");
        } else {
            // If skipping an extra build, end turn
            usingGodPower = false;
            endPlayerTurn();
        }
    }

    /**
     * Handle move action
     *
     * @param worker   The worker to move
     * @param location The location to move to
     */
    private void handleMoveAction(Worker worker, Location location) {
        // Get current location before moving
        Location previousLocation = gameEngine.getGameMap().getWorkerLocation(worker);

        // Create the move action
        MoveAction moveAction = new MoveAction(worker, location);

        // Update the god card action history BEFORE executing the action
        godCardManager.updateUserActionHistory(currentPlayer, moveAction, gameEngine.getGameMap());
        godCardManager.updateEnemyActionHistory(currentPlayer, moveAction, gameEngine.getGameMap());

        // Execute the move
        moveAction.execute(gameEngine.getGameMap());

        // If we're using a god power, don't set hasMoved again
        if (!usingGodPower) {
            currentPlayer.setHasMoved(true);

            // Save the active worker for potential god power use
            activeWorker = worker;
        }

        // Check for win condition - player moved to level 3
        if (checkWinCondition(worker, previousLocation, location)) {
            // Handle win
            JOptionPane.showMessageDialog(gameDisplay,
                    "Player " + (gameEngine.getPlayers().indexOf(currentPlayer) + 1) +
                            " wins by moving to level 3!",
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
        gameDisplay.clearSelections();
        updateDisplay();

        // If using god power and it was a second move, now go to build phase
        if (usingGodPower && waitingForMove) {
            waitingForMove = false;
            usingGodPower = false;

            // Show valid build locations for the moved worker
            List<Location> validBuildLocations = getValidBuildLocations(worker);
            gameDisplay.setValidBuildLocations(worker, validBuildLocations);
            gameDisplay.setStatusMessage("Select a location to build on");
            return;
        }

        // Check if there's a second move available through god powers
        if (!usingGodPower && checkForAdditionalMoveActions(worker)) {
            return; // We have a second move, don't go to build phase yet
        }

        // Normal case - go to build phase after moving
        waitingForMove = false;

        // Show valid build locations for the moved worker
        List<Location> validBuildLocations = getValidBuildLocations(worker);
        gameDisplay.setValidBuildLocations(worker, validBuildLocations);
        gameDisplay.setStatusMessage("Select a location to build on");
    }

    /**
     * Check if player won by moving to level 3
     *
     * @param worker           Worker that moved
     * @param previousLocation Where worker moved from
     * @param newLocation      Where worker moved to
     * @return true if player won
     */
    private boolean checkWinCondition(Worker worker, Location previousLocation,
                                      Location newLocation) {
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
     *
     * @param worker   The worker that will build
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

        // Create the appropriate build action
        Action buildAction;
        if (buildDome) {
            buildAction = new BuildDomeAction(worker, location);
        } else {
            buildAction = new BuildAction(worker, location);
        }

        // Update the god card action history BEFORE executing the action
        godCardManager.updateUserActionHistory(currentPlayer, buildAction, gameEngine.getGameMap());
        godCardManager.updateEnemyActionHistory(currentPlayer, buildAction,
                gameEngine.getGameMap());

        // Execute the build action
        buildAction.execute(gameEngine.getGameMap());

        // If using god power, don't set hasBuilt again
        if (!usingGodPower) {
            currentPlayer.setHasBuilt(true);
        }

        // Update display
        gameDisplay.clearSelections();
        updateDisplay();

        // Check for additional build actions from god cards (like Demeter's second build)
        if (!usingGodPower && checkForAdditionalBuildActions(worker)) {
            return; // Don't end turn yet if additional actions are available
        }

        endPlayerTurn();
    }

    /**
     * Check if a worker has additional move actions due to god card powers (like Artemis)
     *
     * @param worker The worker to check
     * @return true if additional move actions are available
     */
    private boolean checkForAdditionalMoveActions(Worker worker) {
        // Clear current actions
        worker.clearActions();

        // We only check for additional moves if the player has moved but not built
        if (currentPlayer.hasMoved() && !currentPlayer.hasBuilt()) {
            // Apply god card powers to get additional actions
            godCardManager.modifyUserActionList(currentPlayer, worker, worker.getActions(),
                    gameEngine.getGameMap());

            // Filter valid move actions
            List<Location> validMoveLocations = new ArrayList<>();
            for (Action action : worker.getActions()) {
                if (action.getFunctionality() == ActionFunctionality.MOVE) {
                    validMoveLocations.add(action.getLocation());
                }
            }

            // If there are additional move actions available
            if (!validMoveLocations.isEmpty()) {
                usingGodPower = true;
                waitingForMove = true;
                activeWorker = worker;

                // Add "Skip" option by adding a special action
                worker.addAction(new DoNothingAction(worker,
                        gameEngine.getGameMap().getWorkerLocation(worker)));

                gameDisplay.setValidMoveLocations(worker, validMoveLocations);
                gameDisplay.setStatusMessage(
                        "God Power: Select a destination for extra move (or click worker to skip)");

                // Show the option to skip in the UI
                addSkipOptionToUI(worker);

                return true;
            }
        }

        return false;
    }

    /**
     * Check if a worker has additional build actions due to god card powers (like Demeter)
     *
     * @param worker The worker to check
     * @return true if additional build actions are available
     */
    private boolean checkForAdditionalBuildActions(Worker worker) {
        // Clear current actions
        worker.clearActions();

        // We only check for additional builds if the player has moved and built
        if (currentPlayer.hasMoved() && currentPlayer.hasBuilt()) {
            // Apply god card powers to get additional actions
            godCardManager.modifyUserActionList(currentPlayer, worker, worker.getActions(),
                    gameEngine.getGameMap());

            // Filter valid build actions
            List<Location> validBuildLocations = new ArrayList<>();
            for (Action action : worker.getActions()) {
                if (action.getFunctionality() == ActionFunctionality.BUILD) {
                    validBuildLocations.add(action.getLocation());
                }
            }

            // If there are additional build actions available
            if (!validBuildLocations.isEmpty()) {
                usingGodPower = true;
                waitingForMove = false;
                activeWorker = worker;

                // Add "Skip" option by adding a special action
                worker.addAction(new DoNothingAction(worker,
                        gameEngine.getGameMap().getWorkerLocation(worker)));

                gameDisplay.setValidBuildLocations(worker, validBuildLocations);
                gameDisplay.setStatusMessage(
                        "God Power: Select a location for extra build (or click worker to skip)");

                // Show the option to skip in the UI
                addSkipOptionToUI(worker);

                return true;
            }
        }

        return false;
    }

    /**
     * Add a visual indication and clickable option to skip using a god power
     *
     * @param worker The worker that can use the god power
     */
    private void addSkipOptionToUI(Worker worker) {
        // Highlight the worker to indicate it can be clicked to skip
        gameDisplay.highlightWorkerForSkip(worker);
    }

    /**
     * Helper function to determine if all {@link Action Actions} provided
     * have the NONE {@link ActionFunctionality}
     */
    private boolean allNoneActionFunctionality(List<Action> actions) {
        for (Action action : actions) {
            if (action.getFunctionality() != ActionFunctionality.NONE) {
                return false;
            }
        }
        return actions.isEmpty() || true;
    }

    /**
     * Get valid move locations for a worker
     *
     * @param worker The worker to get moves for
     * @return List of valid move locations
     */
    private List<Location> getValidMoveLocations(Worker worker) {
        List<Action> actions = new ArrayList<>();
        GameMap gameMap = gameEngine.getGameMap();

        // Get basic move actions
        for (Location location : gameMap.getAdjacentLocations(gameMap.getWorkerLocation(worker))) {
            if (gameMap.canMoveToLocation(worker, location)) {
                actions.add(new MoveAction(worker, location));
            }
        }

        // Apply god card powers to modify available actions
        godCardManager.modifyUserActionList(currentPlayer, worker, actions,
                gameEngine.getGameMap());
        godCardManager.modifyEnemyActionList(currentPlayer, worker, actions,
                gameEngine.getGameMap());

        // Extract locations from the modified action list
        List<Location> validLocations = new ArrayList<>();
        for (Action action : actions) {
            if (action.getFunctionality() == ActionFunctionality.MOVE) {
                validLocations.add(action.getLocation());
            }
        }

        return validLocations;
    }

    /**
     * Get valid build locations for a worker
     *
     * @param worker The worker to get build locations for
     * @return List of valid build locations
     */
    private List<Location> getValidBuildLocations(Worker worker) {
        List<Action> actions = new ArrayList<>();
        GameMap gameMap = gameEngine.getGameMap();

        // Get basic build actions
        for (Location location : gameMap.getAdjacentLocations(gameMap.getWorkerLocation(worker))) {
            if (gameMap.canBuildBuildingAtLocation(location)) {
                actions.add(new BuildAction(worker, location));
            }
            if (gameMap.canBuildDomeAtLocation(location)) {
                actions.add(new BuildDomeAction(worker, location));
            }
        }

        // Apply god card powers to modify available actions
        godCardManager.modifyUserActionList(currentPlayer, worker, actions,
                gameEngine.getGameMap());
        godCardManager.modifyEnemyActionList(currentPlayer, worker, actions,
                gameEngine.getGameMap());

        // Extract locations from the modified action list
        List<Location> validLocations = new ArrayList<>();
        for (Action action : actions) {
            if (action.getFunctionality() == ActionFunctionality.BUILD) {
                validLocations.add(action.getLocation());
            }
        }

        return validLocations;
    }
}