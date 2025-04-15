import Actions.Action;
import Actions.BuildAction;
import Actions.MoveAction;
import Map.Building;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;

import java.util.ArrayList;
import java.util.List;

public class GameEngine {
    private ArrayList<Player> players;
    private GameMap map;

    public GameEngine() {
        setupGame();
    }

    public void setupGame() {
        map = new GameMap(5, 5);

        final int NUM_PLAYERS = 2;
        final int NUM_WORKERS = 2;

        players = new ArrayList<>();

        for (int i = 0; i < NUM_PLAYERS; i++) {
            players.add(new Player());
            for (int j = 0; j < NUM_WORKERS; j++) {
                players.get(i).addWorker(new Worker());
            }
        }
    }

    public void run() {
        for (Player player : players) {
            playTurn(player);
        }
    }

    public void playTurn(Player player) {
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
    }

    public void test() {
        Location location = map.getMap()[1][1];

        List<Location> locations = map.getAdjacentLocations(location);

        for (Location loc : locations) {
            System.out.println(loc);
        }

        map.addWorker(players.get(0).getWorkers().get(0), map.getMap()[0][0]);
        map.addWorker(players.get(0).getWorkers().get(1), map.getMap()[1][2]);

        System.out.println(map);

        playTurn(players.get(0));

        System.out.println(map);

        //map.moveWorker(players.get(0).getWorkers().get(0), map.getMap()[0][1]);

        //System.out.println(map);
    }

    public List<Action> getMoveActions(Worker worker) {
        ArrayList<Action> moveActions = new ArrayList<>();

        for (Location location : map.getAdjacentLocations(map.getWorkerLocation(worker))) {
            if (canMoveToLocation(worker, location)) {
                moveActions.add(new MoveAction(location));
            }
        }

        return moveActions;
    }

    public List<Action> getBuildActions(Worker worker) {
        ArrayList<Action> buildActions = new ArrayList<>();

        for (Location location : map.getAdjacentLocations(map.getWorkerLocation(worker))) {
            if (canBuildAtLocation(location)) {
                buildActions.add(new BuildAction(location));
            }
        }

        return buildActions;
    }

    private boolean canMoveToLocation(Worker worker, Location location) {
        // TODO
        boolean buildingCanMove = true;
        if (map.locationHasBuilding(location)) {
            int workerLevel = map.getBuildingAtLocation(map.getWorkerLocation(worker)).getLevel();
            Building moveLocationBuilding = map.getBuildingAtLocation(location);

            buildingCanMove = !moveLocationBuilding.getHasDome() && (moveLocationBuilding.getLevel() <= workerLevel || (moveLocationBuilding.getLevel() - 1) == workerLevel);
        }

        return !map.locationHasWorker(location) && buildingCanMove;
    }

    private boolean canBuildAtLocation(Location location) {
        // TODO
        boolean buildingCanBuild = true;
        if (map.locationHasBuilding(location)) {
            buildingCanBuild = !map.getBuildingAtLocation(location).getHasDome();
        }
        return !map.locationHasWorker(location) && buildingCanBuild;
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
