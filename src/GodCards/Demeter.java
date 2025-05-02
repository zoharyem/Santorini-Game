package GodCards;

import Actions.*;
import java.util.List;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;

/**
 * A class that used to represent the Demeter god card in the Santorini Game.
 */
public class Demeter extends GodCard implements AffectsUserTurn, UpdateUserActionHistory, Reset {
    private Worker workerThatBuilt;
    private Location originalBuildLocation;

    /**
     * The Demeter constructor.
     */
    public Demeter() {
        super("Demeter", "Your Worker may build one additional time, but not on the same space");
    }

    /**
     * Function representing setting the {@link Player} that has this {@link GodCard},
     * also adds it to the necessary maps in {@link GodCardManager}
     *
     * @param player: The {@link Player} who owns this GodCard
     */
    @Override
    public void setPlayer(Player player) {
        super.setPlayer(player);
        GodCardManager.getInstance().addAffectsUserTurnGodCard(player, this);
        GodCardManager.getInstance().addUpdateUserActionHistory(player, this);
        GodCardManager.getInstance().addReset(player, this);
    }

    /**
     * Function representing this {@link GodCard} affecting its {@link Player Player's} turn,
     * allows the {@link Worker} that built this turn to build again, but not on the same
     * {@link Location}
     *
     * @param worker  {@link Worker} being selected
     * @param actions list of {@link Action Actions} to apply function to
     * @param gameMap the {@link GameMap} being played on
     * @return list of updated {@link Action Actions}
     */
    @Override
    public List<Action> modifyUserActionList(Worker worker, List<Action> actions, GameMap gameMap) {
        // Assumed that only the Worker that normally built that turn, can build again
        if (workerThatBuilt != null && originalBuildLocation != null && player.hasBuilt() &&
                worker == workerThatBuilt) {
            for (Location location : gameMap.getAdjacentLocations(
                    gameMap.getWorkerLocation(worker))) {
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
        return actions;
    }

    /**
     * Function representing this {@link GodCard} knowing its {@link Player Player's}
     * {@link Action Actions},
     * used to track when a {@link Worker} built and where it originally built
     *
     * @param action  {@link Action Action} that was chosen to be executed
     * @param gameMap the {@link GameMap} being played on
     */
    @Override
    public void updateActionHistory(Action action, GameMap gameMap) {
        if (!player.hasBuilt() && action.getFunctionality() == ActionFunctionality.BUILD) {
            workerThatBuilt = action.getWorker();
            originalBuildLocation = action.getLocation();
        }
    }

    /**
     * Function representing this {@link GodCard} being reset at the start
     * of its {@link Player Player's} turn
     * used to reset the variables responsible for holding the {@link Worker} that built
     * and where they originally built
     */
    @Override
    public void reset() {
        workerThatBuilt = null;
        originalBuildLocation = null;
    }
}
