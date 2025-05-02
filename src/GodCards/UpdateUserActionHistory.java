package GodCards;

import Actions.Action;
import Map.GameMap;
import Player.Player;

/**
 * Interface representing the modular ability need for a {@link GodCard}
 * to know all its user's {@link Action Actions}
 */
public interface UpdateUserActionHistory {
    /**
     * Abstract function that a {@link GodCard} that implements this interface
     * will override, represents that {@link GodCard} knowing
     * its user's {@link Action}
     * Should be called right before the {@link Action} is executed
     * Assumes that the {@link Player} currently performing the {@link Action},
     * is the {@link Player} that has this {@link GodCard}
     *
     * @param action  {@link Action Action} that was chosen to be executed
     * @param gameMap the {@link GameMap} being played on
     */
    void updateActionHistory(Action action, GameMap gameMap);
}
