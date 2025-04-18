package Map;

import Player.Worker;

public abstract class Location {
    private int x;
    private int y;

    public Location(int x, int y) {
        this.x = x;
        this.y = y;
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

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public String toString() {
        return "Location at (" + x + ", " + y + ")";
    }
}
