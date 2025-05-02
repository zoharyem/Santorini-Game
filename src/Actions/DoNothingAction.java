package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

/**
 * Class used to represent the action of doing nothing
 */
public class DoNothingAction extends Action {
    /**
     * Constructor for a DoNothingAction
     *
     * @param worker   The {@link Worker} that will do nothing
     * @param location The current {@link Location} of the {@link Worker}
     */
    public DoNothingAction(Worker worker, Location location) {
        super(worker, location);
        functionality = ActionFunctionality.NONE;
    }

    /**
     * Function to representing executing this DoNothingAction,
     * notably empty, as nothing is being done
     *
     * @param gameMap The {@link GameMap} that nothing will be done on
     */
    @Override
    public void execute(GameMap gameMap) {
    }

    /**
     * toString method that converts this DoNothingAction into a String
     *
     * @return String representing this DoNothingAction
     */
    @Override
    public String toString() {
        return "Doing Nothing at " + location;
    }
}
