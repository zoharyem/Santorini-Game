package Map;

import Player.Worker;

public class GameMap {
    private Location[][] map;
    private final int width;
    private final int height;
    private WorkerLocationBiMap workerLocationBiMap;

    public GameMap(int width, int height) {
        this.width = width;
        this.height = height;

        map = new Location[width][height];
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                map[i][j] = new Location();
            }
        }

        workerLocationBiMap = new WorkerLocationBiMap();
    }

    public Location getWorkerLocation(Worker worker) {
        // TODO
        return new Location();
    }

    public Location[][] getMap() {
        return map;
    }

    public WorkerLocationBiMap getWorkerLocationBiMap() {
        return workerLocationBiMap;
    }
}
