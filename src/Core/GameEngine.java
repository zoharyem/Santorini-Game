package Core;

import Actions.*;
import GodCards.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;
import PlayerResources.ResourceManager;

/**
 * Class representing the GameEngine that
 * houses the underlying logic that runs
 * the game of Santorini, also acts
 * as the connection point between
 * the frontend and backend
 */
public class GameEngine {
    private ArrayList<Player> players;
    private GameMap map;
    private final int x;
    private final int y;
    private GodCardManager godCardManager;
    private final Random rand = new Random();
    private ResourceManager resourceManager;
    private boolean resourceConstraintMode;

    /**
     * Constructor for the Core.GameEngine
     *
     * @param x the width of the {@link GameMap}
     * @param y the height of the {@link GameMap}
     */
    public GameEngine(int x, int y, boolean resourceConstraintMode) {
        this.x = x;
        this.y = y;
        this.resourceConstraintMode = resourceConstraintMode;
        setupGame();
    }

    /**
     * Get the list of players
     *
     * @return ArrayList of players
     */
    public ArrayList<Player> getPlayers() {
        return players;
    }

    /**
     * Get the game map
     *
     * @return GameMap
     */
    public GameMap getGameMap() {
        return map;
    }

    /**
     * Function to reset a player's god card
     *
     * @param player The player whose god card should be reset
     */
    public void resetGodCard(Player player) {
        godCardManager.resetGodCard(player);
    }

    /**
     * Function to remove a {@link Player} from the game,
     * also removes all their {@link Worker Workers} from the {@link GameMap}
     * and removes the ability for their {@link GodCard} to continue
     * affecting the game
     *
     * @param player {@link Player} to be removed
     */
    public void removePlayer(Player player) {
        players.remove(player);
        for (Worker worker : player.getWorkers()) {
            map.removeWorker(worker);
        }
        godCardManager.removePlayer(player);
    }

    /**
     * Function to setup the game,
     * Creates the {@link GameMap}, {@link Player Players} and their {@link Worker Workers}
     * Workers are NOT placed on the map - they will be placed during the worker placement phase
     */
    private void setupGame() {
        map = new GameMap(this.x, this.y);

        final int NUM_PLAYERS = 2;
        final int NUM_WORKERS = 2;

        players = new ArrayList<>();

        // Create players and their workers
        for (int i = 0; i < NUM_PLAYERS; i++) {
            players.add(new Player(i + 1));
        }
        resourceManager = ResourceManager.getInstance(this.players);
        godCardManager = GodCardManager.getInstance();
        assignGodCards();
    }

    /**
     * A function that randomly assigns each {@link Player}'s {@link GodCard}s.
     */
    private void assignGodCards() {
        List<GodCard> godCards = new ArrayList<>();
        godCards.add(new Artemis());
        godCards.add(new Demeter());
        godCards.add(new Triton());

        int randomNum;
        for (Player player : this.players) {
            randomNum = rand.nextInt((godCards.size()));
            player.setGodCard(godCards.get(randomNum));
            godCards.get(randomNum).setPlayer(player);
            godCards.remove(randomNum);
        }
    }

    /**
     * Function for running the game, the main game loop
     * Will loop through each {@link Player} and allow them to take their turn
     */
    private void run() {
        for (Player player : players) {
            playTurn(player);

            if (players.size() == 1) {
                // One player remaining, they win
                // TODO
            }
        }
    }

    /**
     * Function to let a {@link Player} play their current turn
     *
     * @param player {@link Player} who is currently playing their turn
     */
    private void playTurn(Player player) {
        resetPlayerTurnStart(player);

        do {
            clearPlayerWorkerActions(player);

            addActionsToWorkers(player);

            for (Worker worker : player.getWorkers()) {
                godCardManager.modifyUserActionList(player, worker, worker.getActions(), map);
                godCardManager.modifyEnemyActionList(player, worker, worker.getActions(), map);
            }

            if (!player.getAllWorkerActions().isEmpty()) {
                playerSelectAction(player);
            }

        } while (!player.getAllWorkerActions().isEmpty());

        if (!player.hasMoved() || !player.hasBuilt()) {
            // "player" didn't move and build on their turn, they lose
            // remove them from the game
            removePlayer(player);
        }
    }

    /**
     * Function to reset all necessary variables
     * for the current {@link Player Player's} turn
     *
     * @param player The {@link Player} who is currently having their turn
     */
    private void resetPlayerTurnStart(Player player) {
        player.reset();
        godCardManager.resetGodCard(player);
    }

    /**
     * Function to add necessary normal {@link Action Actions}
     * to a {@link Player Player's} {@link Worker Workers},
     * if they haven't moved, it will add all {@link MoveAction MoveActions},
     * else if they haven't built, it will add all {@link BuildAction BuildActions},
     * else it will do nothing
     *
     * @param player The {@link Player} whose {@link Worker Workers} will have {@link Action
     * Actions} added
     */
    private void addActionsToWorkers(Player player) {
        if (!player.hasMoved()) {
            for (Worker worker : player.getWorkers()) {
                List<Action> workerMoveAction = getMoveActions(worker);
                worker.addActions(workerMoveAction);
            }
        } else if (!player.hasBuilt()) {
            for (Worker worker : player.getWorkers()) {
                List<Action> workerBuildAction = getBuildActions(worker);
                worker.addActions(workerBuildAction);
            }
        }
    }

    /**
     * Function that allow a {@link Player} to select an {@link Action}
     * out of their possible {@link Action Actions}, then executes it
     *
     * @param player The {@link Player} who has to select an {@link Action}
     */
    private void playerSelectAction(Player player) {
        // "player" has only DoNothingActions,
        // can happen for example when "player" has "Demeter" GodCard
        // and can't build anything on their second build
        // Just return
        if (allNoneActionFunctionality(player.getAllWorkerActions())) {
            return;
        }
        Action selectedAction = player.getWorkers().get(0).getActions().get(0);

        godCardManager.updateUserActionHistory(player, selectedAction, map);
        godCardManager.updateEnemyActionHistory(player, selectedAction, map);

        if (selectedAction.getFunctionality() == ActionFunctionality.MOVE) {
            player.setHasMoved(true);
        } else if (selectedAction.getFunctionality() == ActionFunctionality.BUILD) {
            player.setHasBuilt(true);
        }

        selectedAction.execute(map);
    }

    /**
     * Helper function to determine if all {@link Action Actions} provided
     * have the NONE {@link ActionFunctionality}, meaning they are {@link DoNothingAction
     * DoNothingActions}
     * used at the start of "playerSelectAction"
     *
     * @param actions list of {@link Action Actions} to be checked
     * @return boolean representing whether all {@link Action Actions} have the NONE
     * {@link ActionFunctionality}
     */
    private boolean allNoneActionFunctionality(List<Action> actions) {
        for (Action action : actions) {
            if (action.getFunctionality() != ActionFunctionality.NONE) {
                return false;
            }
        }
        return true;
    }

    /**
     * Function to get all the {@link MoveAction MoveActions} for a {@link Worker}
     *
     * @param worker The {@link Worker} to get all {@link MoveAction MoveActions} for
     * @return list of {@link MoveAction MoveActions} for the {@link Worker}
     */
    private List<Action> getMoveActions(Worker worker) {
        ArrayList<Action> moveActions = new ArrayList<>();

        for (Location location : map.getAdjacentLocations(map.getWorkerLocation(worker))) {
            if (map.canMoveToLocation(worker, location)) {
                moveActions.add(new MoveAction(worker, location));
            }
        }

        return moveActions;
    }

    /**
     * Function to get all the {@link BuildAction BuildActions} for a {@link Worker}
     *
     * @param worker The {@link Worker} to get all {@link BuildAction BuildActions} for
     * @return list of {@link BuildAction BuildActions} for the {@link Worker}
     */
    private List<Action> getBuildActions(Worker worker) {
        ArrayList<Action> buildActions = new ArrayList<>();

        for (Location location : map.getAdjacentLocations(map.getWorkerLocation(worker))) {
            if (map.canBuildBuildingAtLocation(location)) {
                buildActions.add(new BuildAction(worker, location));
            }
            if (map.canBuildDomeAtLocation(location)) {
                buildActions.add(new BuildDomeAction(worker, location));
            }
        }

        return buildActions;
    }

    /**
     * Clears all {@link Action Actions} for a {@link Player Player's} {@link Worker Workers}
     *
     * @param player The {@link Player} who will have all their {@link Worker Workers'}
     * {@link Action Actions} cleared
     */
    private void clearPlayerWorkerActions(Player player) {
        for (Worker worker : player.getWorkers()) {
            worker.clearActions();
        }
    }

    /**
     * A setter for the gameEngine's map
     * @param gameMap a {@link GameMap}
     */
    public void setMap(GameMap gameMap) {
        this.map = gameMap;
    }

    /**
     * A setter for the gameEngine's {@link ResourceManager}
     */
    public ResourceManager getResourceManager() {
        return resourceManager;
    }
}