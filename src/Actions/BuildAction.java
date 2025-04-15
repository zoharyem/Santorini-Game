package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

public class BuildAction extends Action {
    public BuildAction(Location location) {
        super(location);
    }

    @Override
    public void execute(Worker worker, GameMap gameMap) {
        gameMap.buildBuilding(location);
    }

    @Override
    public String toString() {
        return "Build at " + location;
    }
}
