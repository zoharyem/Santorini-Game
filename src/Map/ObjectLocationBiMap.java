package Map;

import java.util.HashMap;
import java.util.Map;

/**
 * A mapping class used map objects to {@link Location}s and {@link Location}s to objects in the
 * {@link GameMap}.
 * Enables efficient searching for objects and {@link Location}s while reducing dependencies
 * between classes.
 *
 * @param <O> the type of object being tracked.
 * @param <L> the type of {@link Location} being tracked.
 */
public class ObjectLocationBiMap<O, L extends Location> {
    private Map<L, O> locationToObjectMap;
    private Map<O, L> objectToLocationMap;

    /**
     * The constructor for the {@link ObjectLocationBiMap}.
     */
    public ObjectLocationBiMap() {
        locationToObjectMap = new HashMap<L, O>();
        objectToLocationMap = new HashMap<O, L>();
    }

    /**
     * Adds an object to a {@link Location}.
     * If the object or location already exists in the map, the existing entry is replaced.
     *
     * @param object   the object to be mapped.
     * @param location the {@link Location} being mapped.
     * @throws IllegalArgumentException when either of the inputs are already in this bimap
     */
    public void addObject(O object, L location) {
        if (object == null || location == null) {
            throw new IllegalArgumentException("Entries cannot be null");
        }
        if (objectToLocationMap.containsKey(object)) {
            throw new IllegalArgumentException(object + " already in the bimap");
        }
        if (locationToObjectMap.containsKey(location)) {
            throw new IllegalArgumentException(location + " already in the bimap");
        }

        locationToObjectMap.put(location, object);
        objectToLocationMap.put(object, location);
    }

    /**
     * Moves an object to a {@link Location}.
     * Replaces the previous mapping for this {@link Location}.
     *
     * @param object      the object to be mapped.
     * @param newLocation the new {@link Location} being mapped.
     * @throws IllegalArgumentException when newLocation already contains an object
     */
    public void moveObject(O object, L newLocation) {
        if (locationHasObject(newLocation)) {
            throw new IllegalArgumentException(newLocation + " already contains an object");
        }

        locationToObjectMap.remove(objectToLocationMap.get(object));

        locationToObjectMap.put(newLocation, object);
        objectToLocationMap.put(object, newLocation);
    }

    /**
     * Removes an object from a {@link Location}.
     *
     * @param object the object to be removed form the game.
     */
    public void removeObject(O object) {
        locationToObjectMap.remove(objectToLocationMap.get(object));
        objectToLocationMap.remove(object);
    }

    /**
     * Checks if a {@link Location} has an object.
     *
     * @param location the {@link Location} being checked.
     * @return a boolean. true if there is an object at the {@link Location}, False otherwise.
     */
    public boolean locationHasObject(L location) {
        return locationToObjectMap.containsKey(location);
    }

    /**
     * Gets the object at a {@link Location}.
     *
     * @param location the {@link Location} holding the object.
     * @return the object at the {@link Location}.
     */
    public O getObjectAtLocation(L location) {
        return locationToObjectMap.get(location);
    }

    /**
     * Gets the {@link Location} of an object.
     *
     * @param object the object.
     * @return the {@link Location} of the object.
     */
    public Location getObjectLocation(O object) {
        return objectToLocationMap.get(object);
    }
}
