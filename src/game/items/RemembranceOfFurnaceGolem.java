package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.effects.HealingEffect;
/**
 * Represents the "Remembrance of the Furnace Golem" item.
 * <p>
 * This remembrance is awarded for defeating the Furnace Golem and can be traded
 * with the Suspicious Trader for unique rewards. It is marked as tradeable.
 * </p>
 *
 * Created by:
 * @ author Zhen Aun Lim
 * @ version 1.0
 */
public class RemembranceOfFurnaceGolem extends Remembrance {
    /**
     * Constructor for RemembranceOfFurnaceGolem.
     * <p>
     * Initializes the item with its name and adds the tradeable capability.
     * </p>
     */
    public RemembranceOfFurnaceGolem() {
        super("Remembrance of the Furnace Golem");
        this.addCapability(ItemCapability.TRADEABLE);
    }

}
