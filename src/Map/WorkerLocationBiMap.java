package Map;

import Player.Worker;

import java.util.HashMap;
import java.util.Map;

public class WorkerLocationBiMap {
    private Map<Location, Worker> locationToWorkerMap;
    private Map<Worker, Location> workerToLocationMap;

    public static WorkerLocationBiMap instance = null;

    private WorkerLocationBiMap() {
        locationToWorkerMap = new HashMap<>();
        workerToLocationMap = new HashMap<>();
    }

    public static WorkerLocationBiMap getInstance() {
        if (instance == null) {
            instance = new WorkerLocationBiMap();
        }

        return instance;
    }

    public void addWorker(Worker worker, Location location) {
        locationToWorkerMap.put(location, worker);
        workerToLocationMap.put(worker, location);
    }

    public void moveWorker(Worker worker, Location newLocation) {
        locationToWorkerMap.remove(workerToLocationMap.get(worker));

        locationToWorkerMap.put(newLocation, worker);
        workerToLocationMap.put(worker, newLocation);
    }

    public void removeWorker(Worker worker) {
        locationToWorkerMap.remove(workerToLocationMap.get(worker));
        workerToLocationMap.remove(worker);
    }

    public boolean locationHasWorker(Location location) {
        return locationToWorkerMap.containsKey(location);
    }

    public Worker getLocationWorker(Location location) {
        return locationToWorkerMap.get(location);
    }

    public Location getWorkerLocation(Worker worker) {
        return workerToLocationMap.get(worker);
    }
}
