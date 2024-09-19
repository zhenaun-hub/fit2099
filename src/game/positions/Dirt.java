package game.positions;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A class that represents bare dirt.
 * Dirt is burnable, and when burned, it transforms into BurningGround for a duration.
 *
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author Zhen Aun Lim
 * @version 2.0
 */
public class Dirt extends Ground implements Burnable {
    /**
     * Constructor for the Dirt class.
     * Registers the Dirt ground as burnable within the BurnManager.
     */
    public Dirt() {
        super('.', "Dirt");
        BurnManager.registerBurnable("Dirt",this);
    }
    /**
     * Burns the dirt at the specified location, replacing it with BurningGround for 5 turns.
     *
     * @param location the location where the burn effect occurs.
     */
    @Override
    public void burn(Location location) {
        location.setGround(new BurningGround(this, 5));
    }
}