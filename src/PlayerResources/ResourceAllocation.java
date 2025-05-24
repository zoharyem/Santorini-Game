package PlayerResources;

/**
 * A class used to track a player's resources.
 */
public class ResourceAllocation {
    private int resourceAllocation;

    /**
     * The constructor for ResourceAllocation.
     * @param resourceAllocation an integer that represents a starting amount of resources.
     */
    public ResourceAllocation(int resourceAllocation) {
        this.resourceAllocation = resourceAllocation;
    }

    /**
     * A function that adds resource's to a ResourceAllocation
     * @param resources an integer that represents the number of resources being added.
     */
    public void addResources(int resources) {
        this.resourceAllocation += resources;
    }

    /**
     * A function that removes resource's from a ResourceAllocation
     * @param resources an integer that represents the number of resources being removed.
     */
    public void removeResources(int resources) {
        this.resourceAllocation -= resources;
    }

    /**
     * A getter for this classes {@link #resourceAllocation}.
     * @return and integer, the number of resources allocated to this class.
     */
    public int getResourceAllocation() {
        return this.resourceAllocation;
    }


}
