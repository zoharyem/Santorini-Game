package Actions;

import Map.GameMap;
import Map.Location;
import Player.Worker;

public abstract class Action {
    protected Worker worker;
    protected Location location;
    private boolean winsGame;
    protected ActionFunctionality functionality;

    public Action(Worker worker, Location location) {
        this.worker = worker;
        this.location = location;
        winsGame = false;
    }

    public abstract void execute(GameMap gameMap);

    public Worker getWorker() {
        return worker;
    }

    public Location getLocation() {
        return location;
    }

    public boolean isWinsGame() {
        return winsGame;
    }

    public void setWinsGame(boolean winsGame) {
        this.winsGame = winsGame;
    }

    public ActionFunctionality getFunctionality() {
        return functionality;
    }

    @Override
    public String toString() {
        return "BaseAction at " + location;
    }
}
