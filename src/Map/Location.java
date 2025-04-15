package Map;

import Player.Worker;

public class Location {
    private int x;
    private int y;
    private Building building;

    public Location(int x, int y) {
        this.x = x;
        this.y = y;
        building = new Building();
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

    public Building getBuilding() {
        return building;
    }

    @Override
    public String toString() {
        return "Location at (" + x + ", " + y + ")";
    }
}
