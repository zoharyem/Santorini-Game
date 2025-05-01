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
public class Artemis extends GodCard implements AffectsUserTurn, UpdateUserActionHistory, Reset {
    private Worker workerThatMoved; // todo can these variables be moved into the interfaces?
    private Location originalMoveLocation; // todo can these variables be moved into the interfaces?

    /**
     * The Artemis constructor.
     */
    public Artemis() {
        super("Artemis", "Your Worker may move one additional time, but not back to its initial space");
    }

    /**
     * Function representing setting the {@link Player} that has this {@link GodCard},
     * also adds it to the necessary maps in {@link GodCardManager}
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
     * allows the {@link Worker} that moved this turn to move again, but not back to the same {@link Location}
     * @param worker {@link Worker} being selected
     * @param actions list of {@link Action Actions} to apply function to
     * @param gameMap the {@link GameMap} being played on
     * @return list of updated {@link Action Actions}
     */
    @Override
    public List<Action> modifyUserActionList(Worker worker, List<Action> actions, GameMap gameMap) {
        // Assumed that only the Worker that normally moved that turn, can move again
        if (workerThatMoved != null && originalMoveLocation != null && player.hasMoved() && worker == workerThatMoved) {
            for (Location location : gameMap.getAdjacentLocations(gameMap.getWorkerLocation(worker))) {
                if (location != originalMoveLocation && gameMap.canMoveToLocation(worker, location)) {
                    actions.add(new MoveAction(worker, location));
                }
            }

            // No need for DoNothingAction,
            // as there should be BuildActions for normal building phase

            originalMoveLocation = null;
        }

        return actions;
    }

    /**
     * Function representing this {@link GodCard} knowing its {@link Player Player's} {@link Action Actions},
     * used to track when a {@link Worker} moves and where it moved from
     * @param action {@link Action Action} that was chosen to be executed
     * @param gameMap the {@link GameMap} being played on
     */
    @Override
    public void updateActionHistory(Action action, GameMap gameMap) {
        if (!player.hasMoved() && action.getFunctionality() == ActionFunctionality.MOVE) {
            workerThatMoved = action.getWorker();
            originalMoveLocation = gameMap.getWorkerLocation(workerThatMoved);
        }
    }

    /**
     * Function representing this {@link GodCard} being reset at the start
     * of its {@link Player Player's} turn
     * used to reset the variables responsible for holding the {@link Worker} that moved
     * and where they moved from
     */
    @Override
    public void reset() {
        workerThatMoved = null;
        originalMoveLocation = null;
    }
}
