package Map;

import Player.Worker;

import java.util.ArrayList;
import java.util.List;

public class GameMap {
    private Location[][] map;
    private final int width;
    private final int height;
    private ObjectLocationBiMap<Worker, Location> workerLocationBiMap;
    private ObjectLocationBiMap<Building, Location> buildingLocationBiMap;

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

    public Location getWorkerLocation(Worker worker) {
        return workerLocationBiMap.getObjectLocation(worker);
    }

    public boolean locationHasWorker(Location location) {
        return workerLocationBiMap.locationHasObject(location);
    }

    public void addWorker(Worker worker, Location location) {
        workerLocationBiMap.addObject(worker, location);
    }

    public void moveWorker(Worker worker, Location newLocation) {
        workerLocationBiMap.moveObject(worker, newLocation);
    }

    public void removeWorker(Worker worker) {
        workerLocationBiMap.removeObject(worker);
    }

    public Location getBuildingLocation(Building building) {
        return buildingLocationBiMap.getObjectLocation(building);
    }

    public Building getBuildingAtLocation(Location location) {
        return buildingLocationBiMap.getObjectAtLocation(location);
    }

    public boolean locationHasBuilding(Location location) {
        return buildingLocationBiMap.locationHasObject(location);
    }

    public void buildBuilding(Location location) {
        //TODO
        //location.getBuilding().incrementLevel();
        if (!locationHasBuilding(location)) {
            buildingLocationBiMap.addObject(new Building(), location);
        }
        buildingLocationBiMap.getObjectAtLocation(location).incrementLevel();
    }

    public boolean canMoveToLocation(Worker worker, Location location) {
        // TODO
        boolean buildingCanMove = true;
        if (locationHasBuilding(location)) {
            int workerLevel = getBuildingAtLocation(getWorkerLocation(worker)).getLevel();
            Building moveLocationBuilding = getBuildingAtLocation(location);

            buildingCanMove = !moveLocationBuilding.getHasDome() && (moveLocationBuilding.getLevel() <= workerLevel || (moveLocationBuilding.getLevel() - 1) == workerLevel);
        }

        return !locationHasWorker(location) && buildingCanMove;
    }

    public boolean canBuildBuildingAtLocation(Location location) {
        // TODO
        boolean buildingCanBuild = true;
        if (locationHasBuilding(location)) {
            Building building = getBuildingAtLocation(location);
            buildingCanBuild = building.getLevel() < 3 && !building.getHasDome();
        }
        return !locationHasWorker(location) && buildingCanBuild;
    }

    public boolean canBuildDomeAtLocation(Location location) {
        if (locationHasBuilding(location)) {
            Building building = buildingLocationBiMap.getObjectAtLocation(location);
            return building.getLevel() == 3 && !building.getHasDome();
        }
        return false;
    }


    public void buildDome(Location location) {
        //TODO
        //location.getBuilding().setHasDome(true);
        buildingLocationBiMap.getObjectAtLocation(location).setHasDome(true);
    }

    public Location[][] getMap() {
        return map;
    }

    public ObjectLocationBiMap<Worker, Location> getWorkerLocationBiMap() {
        return workerLocationBiMap;
    }

    public ObjectLocationBiMap<Building, Location> getBuildingLocationBiMap() {
        return buildingLocationBiMap;
    }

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
                    builder.append(getBuildingAtLocation(location).getLevel());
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
