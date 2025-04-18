package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

public class DoNothingAction extends Action {
    public DoNothingAction(Worker worker, Location location) {
        super(worker, location);
        functionality = ActionFunctionality.NONE;
    }

    @Override
    public void execute(GameMap gameMap) {}
}
