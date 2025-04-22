package GodCards;

import Actions.Action;
import Map.GameMap;
import Player.Player;

import java.util.List;

/**
 * An abstract class that used to represent a basic god card in the Santorini Game.
 */
public abstract class GodCard {
    protected String name;
    protected String powerDescription;
    protected Player player;

    /**
     * The GodClass constructor.
     * @param name: The name of the god represented by this {@link GodCard}
     * @param powerDescription: A string describing the {@link GodCard}'s power.
     */
    public GodCard(String name, String powerDescription) {
        this.name = name;
        this.powerDescription = powerDescription;
    }

    /**
     * A setter for this GodCards Player variable.
     * @param player: The {@link Player} who owns this GodCard
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * A function that accepts a list of {@link Action} objects and modifies them.
     * This function allows the {@link GodCard}'s power to affect the game through a {@link Player}'s {@link Action}s.
     * @param gameMap: The {@link GameMap} this god belongs to.
     * @param actions: a list of {@link Action} objects to be modified.
     * @return a list of possibly modified {@link Action} objects.
     */
    public abstract List<Action> modifyUserActionList(GameMap gameMap, List<Action> actions);

    // todo Needs to be done right before the Action is executed and variables updated

    /**
     * Todo: This function shouldnt be here if the variables are being updated are not in this class too.
     * A function that updates the GodCard's knowledge of Player's previous {@link Action}.
     * @param action The {@link Action} being checked.
     */
    public abstract void updateActionHistory(Action action);

    /**
     * Todo: This function shouldnt be here if the variables are being updated are not in this class too.
     * A function that is used to resent the {@link GodCard}'s variables tracking a player's last move.
     */
    public void reset() {}

    /**
     * A getter for this GodCard's name.
     * @return this object's {@link GodCard#name}.
     */
    public String getName() {
        return name;
    }

    /**
     * A getter for this GodCard's power description.
     * @return this object's {@link GodCard#powerDescription}.
     */
    public String getPowerDescription() {
        return powerDescription;
    }
}
