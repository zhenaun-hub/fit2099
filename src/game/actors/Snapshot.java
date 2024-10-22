package game.actors;

import java.util.HashMap;
import java.util.Map;

public class Snapshot {
    private final Map<String, Object> savedData = new HashMap<>();

    // Save data as key value pair
    public void save(String key, Object value) {
        savedData.put(key, value);
    }
    // Retrieve data
    public Object get(String key) {
        return savedData.get(key);
    }

}
