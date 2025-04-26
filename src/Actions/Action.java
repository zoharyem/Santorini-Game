package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

/**
 * Abstract class used to represent an Action that
 * can be taken by a {@link Worker}
 */
public abstract class Action {
    protected Worker worker; //todo we might bea elt to get rid of this circular dependency
    protected Location location;
    private boolean winsGame;
    protected ActionFunctionality functionality;

    /**
     * Constructor for an Action
     * @param worker The {@link Worker} that will execute this Action
     * @param location The {@link Location} that this Action will affect
     */
    public Action(Worker worker, Location location) {
        this.worker = worker;
        this.location = location;
        winsGame = false;
    }

    /**
     * Abstract function representing this Action being executed
     * @param gameMap The {@link GameMap} that this Action will affect/take place on
     */
    public abstract void execute(GameMap gameMap);

    /**
     * Function to get the {@link Worker} that will
     * execute this Action
     * @return the {@link Worker} that will execute this Action
     */
    public Worker getWorker() {
        return worker;
    }

    /**
     * Function to get the {@link Location} that will
     * be affected by this Action
     * @return the {@link Location} that will be affected
     */
    public Location getLocation() {
        return location;
    }

    /**
     * Function to determine whether this Action
     * will win the game
     * @return boolean representing whether this Action will win the game
     */
    public boolean isWinsGame() {
        return winsGame;
    }

    /**
     * Function to set whether this Action
     * will win the game
     * @param winsGame boolean representing whether this Action will win the gmae
     */
    public void setWinsGame(boolean winsGame) {
        this.winsGame = winsGame;
    }

    /**
     * Function to get the {@link ActionFunctionality} of this Action
     * @return {@link ActionFunctionality} of this Action
     */
    public ActionFunctionality getFunctionality() {
        return functionality;
    }

    /**
     * toString method that converts this Action into a String
     * may be overridden in child classes for more accurate information
     * @return String representing this Action
     */
    @Override
    public String toString() {
        return "BaseAction at " + location;
    }
}
