import Actions.*;
import GodCards.Artemis;
import GodCards.Demeter;
import GodCards.GodCard;
import GodCards.GodCardManager;
import Map.Building;
import Map.GameMap;
import Map.LevelLimits;
import Map.Location;
import Player.Player;
import Player.Worker;
import Display.GameDisplay;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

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
    private Worker selectedWorker;
    private final Random rand =  new Random();
    private GameDisplay disp = new GameDisplay();

    /**
     * Constructor for the GameEngine
     * @param x the width of the {@link GameMap}
     * @param y the height of the {@link GameMap}
     */
    public GameEngine(int x, int y) {
        this.x = x;
        this.y = y;
        setupGame();
    }

    /**
     * Function to setup the game,
     * mainly involved creating the {@link GameMap},
     * creating the {@link Player Players} and their {@link Worker Workers}
     * As well as randomly assigning {@link GodCard GodCards} and
     * randomising the position of the {@link Worker Workers}
     */
    private void setupGame() {
        map = new GameMap(this.x, this.y); //Todo not hardcore map size

        final int NUM_PLAYERS = 2;
        final int NUM_WORKERS = 2;

        players = new ArrayList<>();

        for (int i = 0; i < NUM_PLAYERS; i++) { // todo maybe overkill but could move this into player to remove dependency on worker?
            players.add(new Player());
            for (int j = 0; j < NUM_WORKERS; j++) {
                Worker worker = new Worker();
                players.get(i).addWorker(worker);
                while (true) {
                    int randX = rand.nextInt(this.x);
                    int randY = rand.nextInt(this.y);
                    Location randLocation = this.map.getLocation(randX, randY);
                    if (!this.map.locationHasWorker(randLocation) && this.map.locationCanHaveWorker(randLocation)) {
                        this.map.addWorker(worker, randLocation);
                        break;
                    }
                }
            }
        }

        godCardManager = GodCardManager.getInstance();
        assignGodCards();
        this.disp.setPlayerMap(this.map,this.players);
    }

    /**
     * A function that randomly assigns each {@link Player}'s {@link GodCard}s.
     */
    private void assignGodCards() {
        List<GodCard> godCards = new ArrayList<>();
        godCards.add(new Artemis());
        godCards.add(new Demeter());

        int randomNum;
        for(Player player: this.players) {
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
    public void run() {
        this.disp.showMainScreen();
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
     * @param player {@link Player} who is currently playing their turn
     */
    private void playTurn(Player player) {
        resetPlayerTurnStart(player);
        System.out.println(map);

        do {
            this.disp.refresh();
            clearPlayerWorkerActions(player);

            addActionsToWorkers(player);

            for (Worker worker : player.getWorkers()) {
                godCardManager.modifyUserActionList(player, worker, worker.getActions(), map);
                setWinGame(player, worker);
                godCardManager.modifyEnemyActionList(player, worker, worker.getActions(), map);
            }
            this.disp.refresh();
            if (!player.getAllWorkerActions().isEmpty()) {
                playerSelectAction(player);
                System.out.println(map);
            }

        } while (!player.getAllWorkerActions().isEmpty());

        if (!player.hasMoved() || !player.hasBuilt()) {
            // "player" didn't move and build on their turn, they lose
            // remove them from the game
            removePlayer(player);
        }
    }

    /**
     * Function to remove a {@link Player} from the game,
     * also removes all their {@link Worker Workers} from the {@link GameMap}
     * and removes the ability for their {@link GodCard} to continue
     * affecting the game
     * @param player {@link Player} to be removed
     */
    private void removePlayer(Player player) {
        players.remove(player);
        for (Worker worker : player.getWorkers()) {
            map.removeWorker(worker);
        }
        godCardManager.removePlayer(player);
    }

    /**
     * Function to reset all necessary variables
     * for the current {@link Player Player's} turn
     * @param player The {@link Player} who is currently having their turn
     */
    private void resetPlayerTurnStart(Player player) {
        selectedWorker = null;
        player.reset();
        godCardManager.resetGodCard(player);
    }

    /**
     * Function to add necessary normal {@link Action Actions}
     * to a {@link Player Player's} {@link Worker Workers},
     * if they haven't moved, it will add all {@link MoveAction MoveActions},
     * else if they haven't built, it will add all {@link BuildAction BuildActions},
     * else it will do nothing
     * @param player The {@link Player} whose {@link Worker Workers} will have {@link Action Actions} added
     */
    private void addActionsToWorkers(Player player) { // todo possibly move into player
        if (!player.hasMoved()) {
            for (Worker worker : player.getWorkers()) {
                List<Action> workerMoveAction = getMoveActions(worker);
                worker.addActions(workerMoveAction);
            }
        } else if (!player.hasBuilt()) {
            if (selectedWorker != null) {
                List<Action> workerBuildAction = getBuildActions(selectedWorker);
                selectedWorker.addActions(workerBuildAction);
            } else {
                // Failsafe, in case a GodCard sets "hasMoved" in "player"
                // to true, then both Workers could build
                for (Worker worker : player.getWorkers()) {
                    List<Action> workerBuildAction = getBuildActions(worker);
                    worker.addActions(workerBuildAction);
                }
            }
        }
    }

    /**
     * Function that allow a {@link Player} to select an {@link Action}
     * out of their possible {@link Action Actions}, then executes it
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

        // TODO
        Action selectedAction = this.disp.waitForSelection();


        // Assumed that if "selectedWorker" is already set
        // there should be no way to select an Action
        // that doesn't have that Worker
        selectedWorker = selectedAction.getWorker();

        godCardManager.updateUserActionHistory(player, selectedAction, map);
        godCardManager.updateEnemyActionHistory(player, selectedAction, map);

        if (selectedAction.getFunctionality() == ActionFunctionality.MOVE) {
            player.setHasMoved(true);
        } else if (selectedAction.getFunctionality() == ActionFunctionality.BUILD) {
            player.setHasBuilt(true);
        }

        selectedAction.execute(map);

        if (!selectedAction.getWinners().isEmpty()) {
            winGame(selectedAction.getWinners());
        }
    }

    /**
     * Function to set whether every {@link Action} of a
     * {@link Worker Worker} would win the game
     * @param worker {@link Worker} to set
     */
    private void setWinGame(Player player, Worker worker) {
        Building workerBuilding = map.getBuildingAtLocation(map.getWorkerLocation(worker));
        int workerLevel = LevelLimits.MINIMUM_LEVEL;
        if (workerBuilding != null) {
            workerLevel = workerBuilding.getLevel();
        }

        for (Action action : worker.getActions()) {
            Building targetBuilding = map.getBuildingAtLocation(action.getLocation());
            // "targetBuilding" can be null
            // if there is no Building at that Locations
            if (workerBuilding != null && targetBuilding != null &&
                    action.getFunctionality() == ActionFunctionality.MOVE &&
                    workerLevel < LevelLimits.MAXIMUM_LEVEL &&
                    targetBuilding.getLevel() == LevelLimits.MAXIMUM_LEVEL) {
                // If "action" causes the "worker" to move from <LevelLimits.MAXIMUM_LEVEL
                // up to LevelLimits.MAXIMUM_LEVEL, it wins the game
                action.addWinner(player);
            }
        }
    }

    /**
     * Function called when an {@link Action} causes
     * a {@link Player Player(s)} to win the game
     * @param winners Set of all {@link Player Players} that will win
     */
    private void winGame(Set<Player> winners) {
        if (winners.size() > 1) {
            // Multiple winners, draw
            // TODO
        } else if (winners.size() == 1) {
            // One winner
            // TODO
        } else {
            // "winners.size()" == 0, should not be possible
            throw new IllegalArgumentException("Winners set is empty");
        }
    }

    /**
     * Helper function to determine if all {@link Action Actions} provided
     * have the NONE {@link ActionFunctionality}, meaning they are {@link DoNothingAction DoNothingActions}
     * used at the start of "playerSelectAction"
     * @param actions list of {@link Action Actions} to be checked
     * @return boolean representing whether all {@link Action Actions} have the NONE {@link ActionFunctionality}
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
     * @param player The {@link Player} who will have all their {@link Worker Workers'} {@link Action Actions} cleared
     */
    private void clearPlayerWorkerActions(Player player) {
        for (Worker worker : player.getWorkers()) {
            worker.clearActions();
        }
    }

    public void test() {
        System.out.println(players.get(0).getGodCard().getName());
        //map.addWorker(players.get(0).getWorkers().get(0), map.getMap()[0][0]);
        //map.addWorker(players.get(0).getWorkers().get(1), map.getMap()[1][2]);

        playTurn(players.get(0));

        //map.moveWorker(players.get(0).getWorkers().get(0), map.getMap()[0][1]);

        //System.out.println(map);
    }

    public static void main(String[] args) {
        GameEngine gameEngine = new GameEngine(5, 5);
        gameEngine.test();
    }
}
