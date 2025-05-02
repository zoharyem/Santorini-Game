package GodCards;

import Player.Player;

/**
 * An abstract class that used to represent a basic god card in the Santorini Game.
 */
public abstract class GodCard {
    protected String name;
    protected String powerDescription;
    protected Player player;

    /**
     * The GodClass constructor.
     *
     * @param name:             The name of the god represented by this {@link GodCard}
     * @param powerDescription: A string describing the {@link GodCard}'s power.
     */
    public GodCard(String name, String powerDescription) {
        this.name = name;
        this.powerDescription = powerDescription;
    }

    /**
     * A setter for this GodCards Player variable.
     *
     * @param player: The {@link Player} who owns this GodCard
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * A getter for this GodCard's name.
     *
     * @return this object's {@link GodCard#name}.
     */
    public String getName() {
        return name;
    }

    /**
     * A getter for this GodCard's power description.
     *
     * @return this object's {@link GodCard#powerDescription}.
     */
    public String getPowerDescription() {
        return powerDescription;
    }
}
