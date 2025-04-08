package Map;

import Player.Worker;

public class Location {
    private Building building = new Building();
    private Worker worker = null;

    public Location() {
    }

    /*
    Unsure if code goes here, due to potential issues with GodCard powers, keeping it commented out for now

    public boolean canWorkerEnter(Worker worker, GameMap gameMap) {
        if (getBuilding().getLevel().hasDome()) {
            return false;
        }

        if (worker != null) {
            return false;
        }

        int workerLevel = gameMap.getWorkerLocation(worker).getBuilding().getLevel();

        if (getBuilding().getLevel() <= workerLevel || (getBuilding().getLevel() - 1) == workerLevel) {
            return true;
        }

        return false;
    }
     */

    public Building getBuilding() {
        return building;
    }

    public Worker getWorker() {
        return worker;
    }

    public void setWorker(Worker worker) {
        this.worker = worker;
    }
}
