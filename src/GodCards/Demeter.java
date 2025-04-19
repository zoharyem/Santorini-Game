package GodCards;

import Actions.*;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;

import java.util.List;

/**
 * A class that used to represent the Demeter god card in the Santorini Game.
 */
public class Demeter extends GodCard{
    private Worker workerThatBuilt;
    private Location originalBuildLocation;

    /**
     * The Demeter constructor.
     * @param player: The {@link Player} who owns this GodCard
     */
    public Demeter(Player player) {
        super("Demeter", "Your Worker may build one additional time, but not on the same space", player);
    }

    /**
     * A function that accepts a list of {@link Action} objects and modifies them.
     * This function allows {@link Demeter}'s power to affect the game through a {@link Player}'s {@link Action}s.
     * The Player is given the option to move a worker one more time, except from the square that worker initially came from.
     * @param gameMap: The {@link GameMap} this god belongs to.
     * @param actions: a list of {@link Action} objects to be modified.
     * @return a list of possibly modified {@link Action} objects.
     */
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

    /**
     * Todo: This function shouldnt be here if the variables are being updated are not in this class too.
     * A function that updates the GodCard's knowledge of Player's previous {@link Action}.
     * @param action The {@link Action} being checked.
     */
    @Override
    public void updateActionHistory(Action action) {
        if (!player.hasBuilt() && action.getFunctionality() == ActionFunctionality.BUILD) {
            workerThatBuilt = action.getWorker();
            originalBuildLocation = action.getLocation();
        }
    }

    /**
     * Todo: This function shouldnt be here if the variables are being updated are not in this class too.
     * A function that is used to resent the {@link GodCard}'s variables tracking a player's last move.
     */
    @Override
    public void reset() {
        workerThatBuilt = null;
        originalBuildLocation = null;
    }
}
