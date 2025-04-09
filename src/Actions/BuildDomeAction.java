package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

public class BuildDomeAction extends Action {
    public BuildDomeAction(Location location) {
        super(location);
    }

    @Override
    public void execute(Worker worker, GameMap gameMap) {
        gameMap.buildDome(location);
    }
}
