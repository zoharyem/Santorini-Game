package Map;

import Player.Worker;

import java.util.ArrayList;
import java.util.List;

public class GameMap {
    private Location[][] map;
    private final int width;
    private final int height;
    private WorkerLocationBiMap workerLocationBiMap;

    public GameMap(int width, int height) {
        this.width = width;
        this.height = height;

        map = new Location[width][height];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                map[x][y] = new Location(x, y);
            }
        }

        workerLocationBiMap = new WorkerLocationBiMap();
    }

    public Location getWorkerLocation(Worker worker) {
        return workerLocationBiMap.getWorkerLocation(worker);
    }

    public boolean locationHasWorker(Location location) {
        return workerLocationBiMap.locationHasWorker(location);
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

    public void addWorker(Worker worker, Location location) {
        workerLocationBiMap.addWorker(worker, location);
    }

    public void moveWorker(Worker worker, Location newLocation) {
        workerLocationBiMap.moveWorker(worker, newLocation);
    }

    public void buildBuilding(Location location) {
        //TODO
        location.getBuilding().incrementLevel();
    }

    public void buildDome(Location location) {
        //TODO
        location.getBuilding().setHasDome(true);
    }

    public Location[][] getMap() {
        return map;
    }

    public WorkerLocationBiMap getWorkerLocationBiMap() {
        return workerLocationBiMap;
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
                } else if (location.getBuilding().getLevel() > 0) {
                    builder.append(location.getBuilding().getLevel());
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
