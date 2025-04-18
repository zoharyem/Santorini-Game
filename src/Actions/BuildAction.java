package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

public class BuildAction extends Action {
    public BuildAction(Worker worker, Location location) {
        super(worker, location);
        functionality = ActionFunctionality.BUILD;
    }

    @Override
    public void execute(GameMap gameMap) {
        gameMap.buildBuilding(location);
    }

    @Override
    public String toString() {
        return "Build at " + location;
    }
}
