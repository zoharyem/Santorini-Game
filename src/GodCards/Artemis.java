package GodCards;

import Actions.Action;
import Actions.ActionFunctionality;
import Actions.MoveAction;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;

import java.util.List;

/**
 * A class that used to represent the Demeter god card in the Santorini Game.
 */
public class Artemis extends GodCard {
    private Worker workerThatMoved;
    private Location originalMoveLocation;

    /**
     * The Artemis constructor.
     * @param player: The {@link Player} who owns this GodCard
     */
    public Artemis(Player player) {
        super("Artemis", "Your Worker may move one additional time, but not back to its initial space", player);
    }

    @Override
    public List<Action> modifyUserActionList(GameMap gameMap, List<Action> actions) {
        if (!actions.isEmpty()) {
            Worker worker = actions.getFirst().getWorker();
            // Assumed that only the Worker that normally moved that turn, can move again
            if (player.hasMoved() && worker == workerThatMoved) {
                for (Location location : gameMap.getAdjacentLocations(gameMap.getWorkerLocation(worker))) {
                    if (location != originalMoveLocation && gameMap.canMoveToLocation(worker, location)) {
                        actions.add(new MoveAction(worker, location));
                    }
                }

                // No need for DoNothingAction,
                // as there should be BuildActions for normal building phase

                originalMoveLocation = null;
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
        if (!player.hasMoved() && action.getFunctionality() == ActionFunctionality.MOVE) {
            workerThatMoved = action.getWorker();
            originalMoveLocation = action.getLocation();
        }
    }

    /**
     * Todo: This function shouldnt be here if the variables are being updated are not in this class too.
     * A function that is used to resent the {@link GodCard}'s variables tracking a player's last move.
     */
    @Override
    public void reset() {
        workerThatMoved = null;
        originalMoveLocation = null;
    }
}
