package GodCards;

import Actions.Action;
import Map.GameMap;
import Player.Player;
import Player.Worker;
import java.util.List;

/**
 * Interface representing the modular ability of a {@link GodCard}
 * to be able to allow for additional moves.
 */
public interface AllowsAdditionalMove {
    //todo docs
    /**
     * Abstract function that a {@link GodCard} that implements this interface
     * will override, represents that {@link GodCard} modifying its user's turn
     * and their available {@link Action Actions}
     * Assumes that the {@link Player} currently having their turn,
     * is the {@link Player} that has this {@link GodCard}
     *
     * @param worker  {@link Worker} being selected
     * @param gameMap the {@link GameMap} being played on
     * @return list of updated {@link Action Actions}
     */
    boolean AllowsAdditionalMove(Worker worker, GameMap gameMap);
}
