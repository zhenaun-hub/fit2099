package game.positions;

import edu.monash.fit2099.engine.positions.Location;

/**
 * Interface representing a ground type that can be burned.
 * Implementing classes should define what happens when the ground is set on fire.
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public interface Burnable {
    /**
     * Sets the ground at the specified location on fire.
     * Implementing classes should specify how the ground behaves when it is burned.
     *
     * @param location the location where the ground will be burned.
     */
    void burn(Location location);
}
