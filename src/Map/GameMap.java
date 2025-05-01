package Map;

import Player.Worker;

import java.util.ArrayList;
import java.util.List;

/**
 * A Class used to represent the Santorini GameMap.
 * The GameMap comprises a 2-d matrix of {@link Location} objects.
 */
public class GameMap {
    private Location[][] map;
    private final int width;
    private final int height;
    private ObjectLocationBiMap<Worker, Location> workerLocationBiMap;
    private ObjectLocationBiMap<Building, Location> buildingLocationBiMap;

    /**
     * The constructor for the GameMap Class.
     * Instantiates a location on the map for each coordinate.
     *
     * @param width: the width of the map.
     * @param height: the height of the map.
     */

    public GameMap(int width, int height) {
        this.width = width;
        this.height = height;

        map = new Location[width][height];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                map[x][y] = new Ground(x, y);
            }
        }

        workerLocationBiMap = new ObjectLocationBiMap<Worker, Location>();
        buildingLocationBiMap = new ObjectLocationBiMap<Building, Location>();
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    /**
     * A function that returns the adjacent {@link Location}s to a given {@link Location}.
     * @param location: an {@link Location}.
     * @return a list of {@link Location} objects that are adjacent to location in the GameMap.
     */
    public List<Location> getAdjacentLocations(Location location) {
        ArrayList<Location> adjacentLocations = new ArrayList<>();
        for (int i = location.getX() - 1; i < location.getX() + 2; i++) {
            for (int j = location.getY() - 1; j < location.getY() + 2; j++) {
                if (i >= 0 && i < width && j >= 0 && j < height && !(i == location.getX() && j == location.getY())) {
                    adjacentLocations.add(map[i][j]);
                }
            }
        }

        return adjacentLocations;
    }

    /**
     * A function that finds a {@link Location} object located at specific coordinates on the GameMap.
     * @param x: the x coordinate to search.
     * @param y: the y coordinate to search.
     * @return the {@link Location} at the x and y coordinate.
     */
    public Location getLocation(int x, int y) {
        return this.map[x][y];
    }

    /**
     * A function that returns the {@link Location} of a worker.
     * @param worker: a {@link Worker} object.
     * @return The {@link Location} the worker is on.
     */
    public Location getWorkerLocation(Worker worker) {
        return workerLocationBiMap.getObjectLocation(worker);
    }

    /**
     * A function that returns the {@link Worker} at a location.
     * @param location: a {@link Location} object.
     * @return The {@link Worker} the worker at the location.
     */
    public Worker getLocationWorker(Location location) {
        return workerLocationBiMap.getObjectAtLocation(location);
    }

    /**
     * A function that checks if a {@link Location} has a {@link Worker} on it.
     * @param location: a {@link Location} object.
     * @return A boolean indicating whether the Location has a worker.
      */
    public boolean locationHasWorker(Location location) {
        return workerLocationBiMap.locationHasObject(location);
    }

    /**
     * A function that adds a {@link Worker} to a {@link Location}.
     * @param worker an {@link Worker}.
     * @param location an {@link Location}.
     */
    public void addWorker(Worker worker, Location location) {
        if (!location.getFunctionality().contains(LocationFunctionality.ENTERABLE)) {
            throw new IllegalArgumentException(location + " cannot be entered by Workers");
        }
        workerLocationBiMap.addObject(worker, location);
    }

    /**
     * A function that moves a {@link Worker} to a {@link Location}.
     * @param worker an {@link Worker}.
     * @param newLocation an {@link Location} that the worker will move to.
     */
    public void moveWorker(Worker worker, Location newLocation) {
        if (!newLocation.getFunctionality().contains(LocationFunctionality.ENTERABLE)) {
            throw new IllegalArgumentException(newLocation + " cannot be entered by Workers");
        }
        workerLocationBiMap.moveObject(worker, newLocation);
    }

    /**
     * A function that removes a {@link Worker} from a {@link Location}.
     * @param worker an {@link Worker}.
     */
    public void removeWorker(Worker worker) {
        workerLocationBiMap.removeObject(worker);
    }

    /**
     * A function that returns the {@link Location} of a {@link Building}.
     * @param building a {@link Building} object.
     * @return the {@link Location} of the building.
     */
    public Location getBuildingLocation(Building building) {
        return buildingLocationBiMap.getObjectLocation(building);
    }

    /**
     * A function that returns the {@link Building} at a {@link Location}.
     * @param location a {@link Location} on the GameMap
     * @return the {@link Building} at that location or a Null object if no {@link Building} is there.
     */
    public Building getBuildingAtLocation(Location location) {
        return buildingLocationBiMap.getObjectAtLocation(location);
    }

    /**
     * A function that checks if a {@link Location} has a {@link Building}.
     * @param location a {@link Location} on the GameMap
     * @return a boolean. true if the {@link Location} has a {@link Building}, false otherwise.
     */
    public boolean locationHasBuilding(Location location) {
        return buildingLocationBiMap.locationHasObject(location);
    }

    /**
     * A function that constructs a level of a Building.
     * @param location an {@link Location}.
     */
    public void buildBuilding(Location location) {
        if (!location.getFunctionality().contains(LocationFunctionality.BUILDABLE)) {
            throw new IllegalArgumentException(location + " cannot be built on");
        }

        if (!locationHasBuilding(location)) {
            buildingLocationBiMap.addObject(new Building(), location);
        }
        buildingLocationBiMap.getObjectAtLocation(location).incrementLevel();
    }

    /**
     * Function that checks whether a {@link Location}
     * can have a {@link Worker} on it
     * @param location {@link Location} to check
     * @return boolean representing whether the {@link Location} can have a {@link Worker}
     */
    public boolean locationCanHaveWorker(Location location) {
        return !locationHasWorker(location) && location.getFunctionality().contains(LocationFunctionality.ENTERABLE);
    }

    /**
     * A function that checks if a {@link Worker} can move onto a {@link Location}.
     * @param worker a {@link Worker}.
     * @param location a {@link Location}.
     * @return a boolean. true if a {@link Worker} can move onto a {@link Location}, false otherwise.
     */
    public boolean canMoveToLocation(Worker worker, Location location) {
        boolean workerCanMove = true;
        if (locationHasBuilding(location)) {
            int workerLevel = LevelLimits.MINIMUM_LEVEL;
            if (locationHasBuilding(getWorkerLocation(worker))) {
                workerLevel = getBuildingAtLocation(getWorkerLocation(worker)).getLevel();
            }
            Building moveLocationBuilding = getBuildingAtLocation(location);

            workerCanMove = !moveLocationBuilding.getHasDome() && (moveLocationBuilding.getLevel() <= workerLevel || (moveLocationBuilding.getLevel() - 1) == workerLevel);
        }

        return locationCanHaveWorker(location) && workerCanMove;
    }

    /**
     * A function that checks if a level can be built at a {@link Location}.
     * @param location a {@link Location}.
     * @return a boolean. true if a level can be built at this {@link Location}, false otherwise.
     */
    public boolean canBuildBuildingAtLocation(Location location) {
        boolean buildingCanBuild = true;
        if (locationHasBuilding(location)) {
            buildingCanBuild = getBuildingAtLocation(location).canBuildBuilding();
        }
        return !locationHasWorker(location) && buildingCanBuild && location.getFunctionality().contains(LocationFunctionality.BUILDABLE);
    }

    /**
     * A function that checks if a dome can be built at a {@link Location}.
     * @param location a {@link Location}.
     * @return a boolean. true if a dome can be built at this {@link Location}, false otherwise.
     */
    public boolean canBuildDomeAtLocation(Location location) {
        if (locationHasBuilding(location)) {
            Building building = buildingLocationBiMap.getObjectAtLocation(location);
            return !locationHasWorker(location) && building.canBuildDome() && location.getFunctionality().contains(LocationFunctionality.BUILDABLE);
        }
        return false;
    }

    /**
     * A function that constructs a dome on a Building.
     * @param location an {@link Location}.
     */
    public void buildDome(Location location) {
        if (!location.getFunctionality().contains(LocationFunctionality.BUILDABLE)) {
            throw new IllegalArgumentException(location + " cannot be built on");
        }

        if (!locationHasBuilding(location)) {
            buildingLocationBiMap.addObject(new Building(), location);
        }
        buildingLocationBiMap.getObjectAtLocation(location).buildDome();
    }

    /**
     * A function that acts as a getter for this object's {@link GameMap#map}.
     * @return this object's {@link GameMap#map}
     */
    public Location[][] getMap() {
        return map;
    }

    /**
     * toString method that converts this GameMap into a String
     * @return String representing the state of the map
     */
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                Location location = map[i][j];

                builder.append("[");
                if (locationHasWorker(location)) {
                    builder.append("W");
                } else if (locationHasBuilding(location) && getBuildingAtLocation(location).getLevel() > 0) {
                    if (getBuildingAtLocation(location).getHasDome()) {
                        builder.append("D");
                    } else {
                        builder.append(getBuildingAtLocation(location).getLevel());
                    }
                } else {
                    builder.append(" ");
                }
                builder.append("]");
            }

            if (i != width - 1) {
                builder.append("\n");
            }
        }

        return builder.toString();
    }
}
