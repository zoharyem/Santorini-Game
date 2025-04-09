package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

public abstract class Action {
    protected Location location;
    private boolean winsGame;

    public Action(Location location) {
        this.location = location;
        winsGame = false;
    }

    public abstract void execute(Worker worker, GameMap gameMap);

    public boolean isWinsGame() {
        return winsGame;
    }

    public void setWinsGame(boolean winsGame) {
        this.winsGame = winsGame;
    }
}
