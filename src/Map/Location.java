package Map;

import java.util.ArrayList;
import java.util.List;

/**
 * An abstract class used to represent the basic features associated with any location on the
 * {@link GameMap}.
 * Every {@link Location} has coordinates.
 */

public abstract class Location {
    protected int x;
    protected int y;
    protected List<LocationFunctionality> functionality;

    /**
     * The constructor for the Location class.
     *
     * @param x: The x coordinate of this Location.
     * @param y: The y coordinate of this Location.
     */

    public Location(int x, int y) {
        this.x = x;
        this.y = y;
        functionality = new ArrayList<>();
    }

    /**
     * A function that returns the x coordinate of this Location.
     *
     * @return an int.
     */

    public int getX() {
        return x;
    }

    /**
     * A function that returns the y coordinate of this Location.
     *
     * @return an int.
     */
    public int getY() {
        return y;
    }

    public List<LocationFunctionality> getFunctionality() {
        return functionality;
    }

    /**
     * toString method that converts this Location into a String
     *
     * @return String representing this Location
     */
    @Override
    public String toString() {
        return "Location at (" + x + ", " + y + ")";
    }
}
