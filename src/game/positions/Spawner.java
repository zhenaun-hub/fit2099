package game.positions;

import edu.monash.fit2099.engine.positions.Location;

/**
 * Interface representing a spawner that can spawn entities at a location.
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public interface Spawner {
    /**
     * Attempt to spawn entities at this location.
     * @param location The location of the spawner.
     */
    void spawnIfRequired(Location location);
}
