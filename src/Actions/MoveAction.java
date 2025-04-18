package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

public class MoveAction extends Action {
    public MoveAction(Worker worker, Location location) {
        super(worker, location);
        functionality = ActionFunctionality.MOVE;
    }

    @Override
    public void execute(GameMap gameMap) {
        gameMap.moveWorker(worker, location);
    }

    @Override
    public String toString() {
        return "Move Worker to " + location;
    }
}
