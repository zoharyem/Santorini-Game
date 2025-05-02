package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

/**
 * Class used to represent the action of building a normal {@link Map.Building},
 * but not a Dome
 */
public class BuildAction extends Action {
    /**
     * Constructor for a BuildAction
     *
     * @param worker   The {@link Worker} that will execute this BuildAction
     * @param location The {@link Location} that the {@link Map.Building} will be built on
     */
    public BuildAction(Worker worker, Location location) {
        super(worker, location);
        functionality = ActionFunctionality.BUILD;
    }

    /**
     * Function to representing executing this BuildAction,
     * thus building a {@link Map.Building}
     *
     * @param gameMap The {@link GameMap} that the {@link Map.Building} will be built on
     */
    @Override
    public void execute(GameMap gameMap) {
        gameMap.buildBuilding(location);
    }

    /**
     * toString method that converts this BuildAction into a String
     *
     * @return String representing this BuildAction
     */
    @Override
    public String toString() {
        return "Build at " + location;
    }
}
