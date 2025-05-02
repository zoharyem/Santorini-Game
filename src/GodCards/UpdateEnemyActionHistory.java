package GodCards;

import Actions.Action;
import Map.GameMap;
import Player.Player;

/**
 * Interface representing the modular ability need for a {@link GodCard}
 * to know all enemy's {@link Action Actions}
 */
public interface UpdateEnemyActionHistory {
    /**
     * Abstract function that a {@link GodCard} that implements this interface
     * will override, represents that {@link GodCard} knowing
     * an enemy's {@link Action}
     * Should be called right before the {@link Action} is executed
     *
     * @param player  {@link Player} currently having their turn
     * @param action  {@link Action Action} that was chosen to be executed
     * @param gameMap the {@link GameMap} being played on
     */
    void updateActionHistoryFromEnemy(Player player, Action action, GameMap gameMap);
}
