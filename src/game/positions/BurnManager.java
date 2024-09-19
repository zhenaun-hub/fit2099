package game.positions;

import edu.monash.fit2099.engine.positions.Location;

import java.util.HashMap;
import java.util.Map;

/**
 * A class that manages burnable grounds.
 * The BurnManager keeps track of all registered burnable grounds and triggers
 * the burn effect on those grounds when necessary.
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class BurnManager {
    private static Map<String, Burnable> burnableGrounds = new HashMap<>();

    /**
     * Registers a burnable ground.
     *
     * @param groundName the name of the ground type (for example, "Dirt", "Wall")
     * @param burnable   the Burnable behavior
     */
    public static void registerBurnable(String groundName, Burnable burnable) {
        burnableGrounds.put(groundName, burnable);
    }

    /**
     * Triggers the burn effect for the ground at the specified location
     * if the ground type is registered as burnable.
     *
     * @param location the location of the ground to burn.
     */
    public static void triggerBurn(Location location) {
        String groundName = location.getGround().toString();
        Burnable burnable = burnableGrounds.get(groundName);

        if (burnable != null) {
            burnable.burn(location);
        }
    }
}

