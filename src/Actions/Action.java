package Actions;

import java.util.HashSet;
import java.util.Set;
import Map.GameMap;
import Map.Location;
import Player.Player;
import Player.Worker;

/**
 * Abstract class used to represent an Action that
 * can be taken by a {@link Worker}
 */
public abstract class Action {
    protected Worker worker;
    protected Location location;
    protected Set<Player> winners;    // Set allows for >1 Player to "win" from this Action
    protected ActionFunctionality functionality;

    /**
     * Constructor for an Action
     *
     * @param worker   The {@link Worker} that will execute this Action
     * @param location The {@link Location} that this Action will affect
     */
    public Action(Worker worker, Location location) {
        this.worker = worker;
        this.location = location;
        winners = new HashSet<>();
    }

    /**
     * Abstract function representing this Action being executed
     *
     * @param gameMap The {@link GameMap} that this Action will affect/take place on
     */
    public abstract void execute(GameMap gameMap);

    /**
     * Function to get the {@link Worker} that will
     * execute this Action
     *
     * @return the {@link Worker} that will execute this Action
     */
    public Worker getWorker() {
        return worker;
    }

    /**
     * Function to get the {@link Location} that will
     * be affected by this Action
     *
     * @return the {@link Location} that will be affected
     */
    public Location getLocation() {
        return location;
    }

    /**
     * Function to get all {@link Player Players} that
     * would win the game due to this Action being executed
     *
     * @return Set with all {@link Player Players} that will win the game
     */
    public Set<Player> getWinners() {
        return winners;
    }

    /**
     * Function to add a {@link Player}
     * to the Set of {@link Player Players} that will win from this Action
     *
     * @param player {@link Player} to add
     */
    public void addWinner(Player player) {
        winners.add(player);
    }

    /**
     * Function to remove a {@link Player}
     * from the Set of {@link Player Players} that will win from this Action
     *
     * @param player {@link Player} to remove
     */
    public void removeWinner(Player player) {
        winners.remove(player);
    }

    /**
     * Function to get the {@link ActionFunctionality} of this Action
     *
     * @return {@link ActionFunctionality} of this Action
     */
    public ActionFunctionality getFunctionality() {
        return functionality;
    }

    /**
     * toString method that converts this Action into a String
     * may be overridden in child classes for more accurate information
     *
     * @return String representing this Action
     */
    @Override
    public String toString() {
        return "BaseAction at " + location;
    }
}
