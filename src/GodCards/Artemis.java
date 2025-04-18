package GodCards;

import Actions.Action;
import Actions.ActionFunctionality;
import Actions.MoveAction;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;

import java.util.List;

public class Artemis extends GodCard {
    private Worker workerThatMoved;
    private Location originalMoveLocation;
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

    @Override
    public void getChosenAction(Action action) {
        if (!player.hasMoved() && action.getFunctionality() == ActionFunctionality.MOVE) {
            workerThatMoved = action.getWorker();
            originalMoveLocation = action.getLocation();
        }
    }

    @Override
    public void reset() {
        workerThatMoved = null;
        originalMoveLocation = null;
    }
}
