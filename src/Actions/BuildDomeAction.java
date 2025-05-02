package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

/**
 * Class used to represent the action of building a Dome
 */
public class BuildDomeAction extends Action {
    /**
     * Constructor for a BuildDomeAction
     *
     * @param worker   The {@link Worker} that will execute this BuildDomeAction
     * @param location The {@link Location} that the Dome will be built on
     */
    public BuildDomeAction(Worker worker, Location location) {
        super(worker, location);
        functionality = ActionFunctionality.BUILD;
    }

    /**
     * Function to representing executing this BuildDomeAction,
     * thus building a Dome
     *
     * @param gameMap The {@link GameMap} that the Dome will be built on
     */
    @Override
    public void execute(GameMap gameMap) {
        gameMap.buildDome(location);
    }

    /**
     * toString method that converts this BuildDomeAction into a String
     *
     * @return String representing this BuildDomeAction
     */
    @Override
    public String toString() {
        return "Build Dome at " + location;
    }
}
