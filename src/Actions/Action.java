package Actions;

import Map.GameMap;
import Player.Worker;

public abstract class Action {
    public abstract void execute(Worker worker, GameMap gameMap);
}
