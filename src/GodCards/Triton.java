package GodCards;

import Actions.Action;
import Actions.MoveAction;
import java.util.List;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;

/**
 * A class that used to represent the Triton god card in the Santorini Game.
 */
public class Triton extends GodCard implements AffectsUserTurn, Reset, AllowsAdditionalMove {
    private Worker workerThatMoved;

    /**
     * The Triton constructor.
     */
    public Triton() {
        super("Triton",
                "Each time your Worker moves into a perimeter space, it may immediately move again.");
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
        GodCardManager.getInstance().addReset(player, this);
        GodCardManager.getInstance().addAllowsAdditionalMoveGodCard(player, this);
    }

    /**
     * Function representing this {@link GodCard} affecting its {@link Player Player's} turn,
     * allows the {@link Worker} that moved this turn to move again, but not back to the same
     * {@link Location}
     *
     * @param worker  {@link Worker} being selected
     * @param actions list of {@link Action Actions} to apply function to
     * @param gameMap the {@link GameMap} being played on
     * @return list of updated {@link Action Actions}
     */
    @Override
    public List<Action> modifyUserActionList(Worker worker, List<Action> actions, GameMap gameMap) {
        // Assumed that only the Worker that normally moved that turn, can move again
        if (workerThatMoved != null && player.hasMoved() && worker == workerThatMoved) {
            if (locationOnPerimeter(gameMap.getWorkerLocation(worker), gameMap))
                for (Location location : gameMap.getAdjacentLocations(gameMap.getWorkerLocation(worker))) {
                    actions.add(new MoveAction(worker, location));
                }

            // No need for DoNothingAction,
            // as there should be BuildActions for normal building phase
        }

        return actions;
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
    }

    /**
     * A function that Triton uses to check if an {@link Location} is on the perimeter of the {@link GameMap}
     *
     * @param location a location
     * @return a boolean, true isf the {@link Location is on the perimeter. Otherwise, false.}
     */
    public boolean locationOnPerimeter(Location location, GameMap gameMap) {
        return location.getX() == 0 || location.getY() == 0 || location.getX() == gameMap.getWidth() - 1 ||
                location.getY() == gameMap.getHeight() - 1;
    }

    @Override
    /**
     * A function that determines whether this {@link GodCard} is allowing an additional move
     *
     * @param worker the {@link Worker} being moved
     * @param gameMap the {@link GameMap}
     * @return a boolean, true if an additional move is allowed. Otherwise, false.}
     */
    public boolean AllowAdditionalMove(Worker worker, GameMap gameMap) {
        return locationOnPerimeter(gameMap.getWorkerLocation(worker), gameMap);
    }
}
