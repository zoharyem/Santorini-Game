package GodCards;

import Map.GameMap;
import Player.Player;
import Player.Worker;

/**
 * Interface representing the modular ability of a {@link GodCard}
 * to be able to allow for additional moves.
 */
public interface AllowsAdditionalMove {
    /**
     * Abstract function that a {@link GodCard} that implements this interface
     * will override, represents that {@link GodCard} permits the user to make at least one more move.
     * Assumes that the {@link Player} currently having their turn,
     * is the {@link Player} that has this {@link GodCard}
     *
     * @param worker  {@link Worker} being selected
     * @param gameMap the {@link GameMap} being played on
     * @return a boolean, true if an additional move is allowed. Otherwise, false.}
     */
    boolean AllowAdditionalMove(Worker worker, GameMap gameMap);
}
