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
 * @author James Lay
 * @version 2.0
 */
public class Dirt extends Ground {
    /**
     * Constructor for the Dirt class.
     * Registers the Dirt ground as burnable within the BurnManager.
     */
    public Dirt() {
        super('.', "Dirt");
        this.addCapability(Surface.BURNABLE);
    }
}