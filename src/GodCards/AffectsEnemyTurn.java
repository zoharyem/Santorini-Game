package GodCards;

import Actions.Action;
import java.util.List;
import Map.GameMap;
import Player.Player;
import Player.Worker;

/**
 * Interface representing the modular ability of a {@link GodCard}
 * to be able to affect an enemy's turn
 */
public interface AffectsEnemyTurn {
    /**
     * Abstract function that a {@link GodCard} that implements this interface
     * will override, represents that {@link GodCard} modifying an enemy's turn
     * and their available {@link Action Actions}
     *
     * @param player  {@link Player} currently having their turn
     * @param worker  {@link Worker} being selected
     * @param actions list of {@link Action Actions} to apply function to
     * @param gameMap the {@link GameMap} being played on
     * @return list of updated {@link Action Actions}
     */
    List<Action> modifyEnemyActionList(Player player, Worker worker, List<Action> actions,
                                       GameMap gameMap);
}
