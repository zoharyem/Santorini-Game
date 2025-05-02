package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

/**
 * Class used to represent the action of moving
 */
public class MoveAction extends Action {
    /**
     * Constructor for a MoveAction
     *
     * @param worker   The {@link Worker} that will execute this MoveAction
     * @param location The {@link Location} that that will be moved to
     */
    public MoveAction(Worker worker, Location location) {
        super(worker, location);
        functionality = ActionFunctionality.MOVE;
    }

    /**
     * Function to representing executing this MoveAction,
     * thus moving the {@link Worker}
     *
     * @param gameMap The {@link GameMap} that will be moved on
     */
    @Override
    public void execute(GameMap gameMap) {
        gameMap.moveWorker(worker, location);
    }

    /**
     * toString method that converts this MoveAction into a String
     *
     * @return String representing this MoveAction
     */
    @Override
    public String toString() {
        return "Move Worker to " + location;
    }
}
