package Map;

/**
 * A class used to represent a basic type of Location that can be built Upon.
 */
public class BuildableGround extends Location{
    private Building building;

    /**
     * The constuctor for the Buildable Ground.
     * @param x: The x coordinate of this Location.
     * @param y: The x coordinate of this Location.
     */
    public BuildableGround(int x, int y) {
        super(x, y);
        this.building = new Building();
    }

    /**
     * A function that gets the Building associated with this object.
     * @return an {@link Building} object.
     */
    public Building getBuilding() {
        return this.building;
    }
}
