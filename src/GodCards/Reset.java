package GodCards;

import Actions.Action;
import Map.GameMap;
import Player.Player;

/**
 * Interface representing the modular need for a {@link GodCard}
 * to be "reset" at the start of its {@link Player Player's} turn
 */
public interface Reset {
    /**
     * Abstract function that a {@link GodCard} that implements this interface
     * will override, represents that {@link GodCard} being "reset"
     * at the start of its {@link Player Player's} turn
     * Assumes that the {@link Player} currently starting their turn,
     * is the {@link Player} that has this {@link GodCard}
     */
    void reset();
}
