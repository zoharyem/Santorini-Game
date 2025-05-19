package Player;

/**
 * A class used to track a player's resources.
 */
public class ResourceAllocation {
    private int resourceAllocation;

    public ResourceAllocation(int resourceAllocation) {
        this.resourceAllocation = resourceAllocation;
    }

    public void addResources(int resources) {
        this.resourceAllocation += resources;
    }

    public void removeResources(int resources) {
        this.resourceAllocation -= resources;
    }

    public int getResourceAllocation() {
        return this.resourceAllocation;
    }


}
