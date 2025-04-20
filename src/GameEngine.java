import Actions.*;
import GodCards.Artemis;
import GodCards.Demeter;
import GodCards.GodCard;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameEngine {
    private ArrayList<Player> players;
    private ArrayList<GodCard> availableGodCards;
    private GameMap map;
    private final int x;
    private final int y;
    private final Random rand =  new Random();
    public GameEngine(int x, int y) {
        this.x = x;
        this.y = y;
        setupGame();
    }

    public void setupGame() {
        map = new GameMap(this.x, this.y); //Todo not hardcore map size

        final int NUM_PLAYERS = 2;
        final int NUM_WORKERS = 2;

        players = new ArrayList<>();

        for (int i = 0; i < NUM_PLAYERS; i++) {
            players.add(new Player());
            for (int j = 0; j < NUM_WORKERS; j++) {
                Worker newworker = new Worker();
                players.get(i).addWorker(newworker);
                while (true) {
                    int randX = rand.nextInt(this.x);
                    int randY = rand.nextInt(this.y);
                    Location randLocation = this.map.getLocation(randX, randY);
                    if (!this.map.locationHasWorker(randLocation)) {
                        this.map.addWorker(newworker, randLocation);
                        break;
                    }
                }
            }
        }

        availableGodCards.add(new Demeter());
        availableGodCards.add(new Artemis());

        assignGodCards();
    }

    /**
     * A function that randomly assigns each {@link Player}'s {@link GodCard}s.
     */
    private void assignGodCards() {
        int randomNum;
        for(Player player: this.players) {
            randomNum = rand.nextInt((this.availableGodCards.size()));
            player.setGodCard(this.availableGodCards.get(randomNum));
            this.availableGodCards.remove(randomNum);
        }
    }

    public void run() {
        for (Player player : players) {
            playTurn(player);

            if (players.size() == 1) {
                // One player remaining, they win
                // TODO
            }
        }
    }

    public void playTurn(Player player) {
        /*
        ArrayList<Action> moveActions = new ArrayList<>();
        for (Worker worker : player.getWorkers()) {
            List<Action> workerMoveAction = getMoveActions(worker);
            worker.addActions(workerMoveAction);
            moveActions.addAll(workerMoveAction);
        }
        for (Action moveAction : moveActions) {
            System.out.println(moveAction);
        }
        moveActions.get(0).execute(player.getWorkers().get(0), map);

        clearPlayerWorkerActions(player);

        ArrayList<Action> buildActions = new ArrayList<>();
        for (Worker worker : player.getWorkers()) {
            List<Action> workerBuildAction = getBuildActions(worker);
            worker.addActions(workerBuildAction);
            buildActions.addAll(workerBuildAction);
        }
        for (Action buildAction : buildActions) {
            System.out.println(buildAction);
        }
        buildActions.get(0).execute(player.getWorkers().get(0), map);

        clearPlayerWorkerActions(player);
         */

        resetPlayerTurnStart(player);

        System.out.println(map);

        do {
            clearPlayerWorkerActions(player);

            addActionsToWorkers(player);

            for (Worker worker : player.getWorkers()) {
                worker.setActions(player.getGodCard().modifyUserActionList(map, worker.getActions()));
            }

            if (!player.getAllWorkerActions().isEmpty()) {
                playerSelectAction(player);
                System.out.println(map);
            }

        } while (!player.getAllWorkerActions().isEmpty());

        if (!player.hasMoved() || !player.hasBuilt()) {
            // "player" didn't move and build on their turn, they lose
            // TODO
            players.remove(player);
            for (Worker worker : player.getWorkers()) {
                map.removeWorker(worker);
            }
        }
    }

    private void resetPlayerTurnStart(Player player) {
        player.reset();
        player.getGodCard().reset();
    }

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

    private void playerSelectAction(Player player) {
        // "player" has only one Action, that is DoNothingAction,
        // can happen for example when "player" has "Demeter" GodCard
        // and can't build anything on their second build
        // Just return
        if (player.getAllWorkerActions().size() == 1 && player.getAllWorkerActions()
                .getFirst().getFunctionality() == ActionFunctionality.NONE) {
            return;
        }

        for (Worker worker : player.getWorkers()) {
            for (Action action : worker.getActions()) {
                System.out.println(action.toString());
            }
            System.out.println();
        }

        // TODO
        Action selectedAction = player.getWorkers().get(0).getActions().get(0);

        player.getGodCard().updateActionHistory(selectedAction);

        if (selectedAction.getFunctionality() == ActionFunctionality.MOVE) {
            player.setHasMoved(true);
        } else if (selectedAction.getFunctionality() == ActionFunctionality.BUILD) {
            player.setHasBuilt(true);
        }

        selectedAction.execute(map);

        if (selectedAction.isWinsGame()) {
            // TODO
        }
    }

    public void test() {
        map.addWorker(players.get(0).getWorkers().get(0), map.getMap()[0][0]);
        map.addWorker(players.get(0).getWorkers().get(1), map.getMap()[1][2]);

        playTurn(players.get(0));

        //map.moveWorker(players.get(0).getWorkers().get(0), map.getMap()[0][1]);

        //System.out.println(map);
    }

    private List<Action> getMoveActions(Worker worker) {
        ArrayList<Action> moveActions = new ArrayList<>();

        for (Location location : map.getAdjacentLocations(map.getWorkerLocation(worker))) {
            if (map.canMoveToLocation(worker, location)) {
                moveActions.add(new MoveAction(worker, location));
            }
        }

        return moveActions;
    }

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

    private void clearPlayerWorkerActions(Player player) {
        for (Worker worker : player.getWorkers()) {
            worker.clearActions();
        }
    }

    public static void main(String[] args) {
        GameEngine gameEngine = new GameEngine();
        gameEngine.test();
    }
}
