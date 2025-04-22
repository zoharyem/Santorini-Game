package Map;
import Player.Worker;

/**
 * An abstract class used to represent the basic features associated with any location on the {@link GameMap}.
 * Every {@link Location} has coordinates.
 */

public abstract class Location {
    private int x;
    private int y;

    /**
     * The constructor for the Location class.
     * @param x: The x coordinate of this Location.
     * @param y: The y coordinate of this Location.
     */

    public Location(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * A function that returns the x coordinate of this Location.
     * @return an int.
     */

    public int getX() {
        return x;
    }

    /**
     * A function that returns the y coordinate of this Location.
     * @return an int.
     */
    public int getY() {
        return y;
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

    @Override
    public String toString() {
        return "Location at (" + x + ", " + y + ")";
    }
}
