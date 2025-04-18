package GodCards;

import Actions.*;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;

import java.util.List;

public class Demeter extends GodCard{
    private Worker workerThatBuilt;
    private Location originalBuildLocation;

    public Demeter(Player player) {
        super("Demeter", "Your Worker may build one additional time, but not on the same space", player);
    }

    @Override
    public List<Action> modifyUserActionList(GameMap gameMap, List<Action> actions) {
        if (!actions.isEmpty()) {
            Worker worker = actions.getFirst().getWorker();
            // Assumed that only the Worker that normally built that turn, can build again
            if (player.hasBuilt() && worker == workerThatBuilt) {
                for (Location location : gameMap.getAdjacentLocations(gameMap.getWorkerLocation(worker))) {
                    if (location != originalBuildLocation) {
                        if (gameMap.canBuildBuildingAtLocation(location)) {
                            actions.add(new BuildAction(worker, location));
                        }

                        // Assume that "build one additional time" includes the ability to build a dome
                        if (gameMap.canBuildDomeAtLocation(location)) {
                            actions.add(new BuildDomeAction(worker, location));
                        }

                    }
                }

                // DoNothingAction as Player could choose to not build another time
                actions.add(new DoNothingAction(worker, gameMap.getWorkerLocation(worker)));

                originalBuildLocation = null;
            }
        }
        return actions;
    }

    @Override
    public void getChosenAction(Action action) {
        if (!player.hasBuilt() && action.getFunctionality() == ActionFunctionality.BUILD) {
            workerThatBuilt = action.getWorker();
            originalBuildLocation = action.getLocation();
        }
    }

    @Override
    public void reset() {
        workerThatBuilt = null;
        originalBuildLocation = null;
    }
}
