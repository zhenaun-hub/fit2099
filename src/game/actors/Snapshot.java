package game.actors;

import java.util.HashMap;
import java.util.Map;

public class Snapshot {
    /**
     * Snapshot class that holds a snapshot of an actor's state.
     * It stores the state as key-value pairs where the key is the name of the attribute
     * and the value is the saved data.
     *
     * Created by:
     * @author James Lay
     */
    private final Map<String, Object> savedData = new HashMap<>();

    /**
     * Saves a key-value pair representing an attribute and its value.
     *
     * @param key the name of the attribute
     * @param value the value of the attribute
     */
    public void save(String key, Object value) {
        savedData.put(key, value);
    }

    /**
     * Retrieves the value associated with the specified attribute key.
     *
     * @param key the name of the attribute
     * @return the value of the attribute, or null if not found
     */
    public Object get(String key) {
        return savedData.get(key);
    }

}
