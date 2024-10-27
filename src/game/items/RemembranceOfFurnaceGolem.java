package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.effects.HealingEffect;

public class RemembranceOfFurnaceGolem extends Remembrance {
    /**
     * Constructor for Remembrance of the Furnace Golem.
     */
    public RemembranceOfFurnaceGolem() {
        super("Remembrance of the Furnace Golem");
    }

    /**
     * Applies the effects when this remembrance is traded.
     * @param actor The actor trading the remembrance.
     */
    @Override
    public void applyTradeEffects(Actor actor) {
        // Apply healing over time effect equivalent to Crimson Tear
        actor.addStatusEffect(new HealingEffect(30, 5));

        // Add Furnace Engine to inventory
        //actor.addItemToInventory(new FurnaceEngine());
    }
}
