package GodCards;

import Actions.Action;
import java.util.List;
import Map.GameMap;
import Player.Player;
import Player.Worker;

/**
 * Interface representing the modular ability of a {@link GodCard}
 * to be able to affect its user's turn
 */
public interface AffectsUserTurn {
    /**
     * Abstract function that a {@link GodCard} that implements this interface
     * will override, represents that {@link GodCard} modifying its user's turn
     * and their available {@link Action Actions}
     * Assumes that the {@link Player} currently having their turn,
     * is the {@link Player} that has this {@link GodCard}
     *
     * @param worker  {@link Worker} being selected
     * @param actions list of {@link Action Actions} to apply function to
     * @param gameMap the {@link GameMap} being played on
     * @return list of updated {@link Action Actions}
     */
    List<Action> modifyUserActionList(Worker worker, List<Action> actions, GameMap gameMap);
}
