package Map;

import Player.Worker;

import java.util.HashMap;
import java.util.Map;

public class ObjectLocationBiMap<O, L extends Location> {
    private Map<L, O> locationToObjectMap;
    private Map<O, L> objectToLocationMap;

    public ObjectLocationBiMap() {
        locationToObjectMap = new HashMap<L, O>();
        objectToLocationMap = new HashMap<O, L>();
    }

    public void addObject(O object, L location) {
        locationToObjectMap.put(location, object);
        objectToLocationMap.put(object, location);
    }

    public void moveObject(O object, L newLocation) {
        locationToObjectMap.remove(objectToLocationMap.get(object));

        locationToObjectMap.put(newLocation, object);
        objectToLocationMap.put(object, newLocation);
    }

    public void removeObject(O object) {
        locationToObjectMap.remove(objectToLocationMap.get(object));
        objectToLocationMap.remove(object);
    }

    public boolean locationHasObject(L location) {
        return locationToObjectMap.containsKey(location);
    }

    public O getObjectAtLocation(L location) {
        return locationToObjectMap.get(location);
    }

    public Location getObjectLocation(O object) {
        return objectToLocationMap.get(object);
    }
}
