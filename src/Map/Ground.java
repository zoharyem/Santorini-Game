package Map;

/**
 * A function that represents a {@link Location} of a type Ground.
 */
public class Ground extends Location {
    /**
     * The constructor for the Ground Class.
     *
     * @param x the ground's x coordinate.
     * @param y the ground's y coordinate.
     */
    public Ground(int x, int y) {
        super(x, y);
        functionality.add(LocationFunctionality.BUILDABLE);
        functionality.add(LocationFunctionality.ENTERABLE);
    }
}
