package Actions;

import Map.GameMap;
import Player.Worker;

public abstract class Action {
    private boolean winsGame;

    public Action() {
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
