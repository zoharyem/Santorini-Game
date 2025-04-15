package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

public class MoveAction extends Action {
    public MoveAction(Location location) {
        super(location);
    }

    @Override
    public void execute(Worker worker, GameMap gameMap) {
        gameMap.moveWorker(worker, location);
    }

    @Override
    public String toString() {
        return "Move Worker to " + location;
    }
}
