package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.effects.HealingEffect;

public class RemembranceOfFurnaceGolem extends Remembrance {
    /**
     * Constructor for Remembrance of the Furnace Golem.
     */
    public RemembranceOfFurnaceGolem() {
        super("Remembrance of the Furnace Golem");
        this.addCapability(ItemCapability.TRADEABLE);
    }

}
