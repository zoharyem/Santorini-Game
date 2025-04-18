package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

public class BuildDomeAction extends Action {
    public BuildDomeAction(Worker worker, Location location) {
        super(worker, location);
        functionality = ActionFunctionality.BUILD;
    }

    @Override
    public void execute(GameMap gameMap) {
        gameMap.buildDome(location);
    }
}
