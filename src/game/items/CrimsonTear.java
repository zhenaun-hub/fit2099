package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.effects.HealingEffect;
/**
 * Represents a single-use consumable item that applies a healing effect to the actor.
 * The healing effect gradually restores the actor's health over a number of turns.
 *
 * Created by:
 * @author James Lay
 */
public class CrimsonTear extends SingleUseConsumable {
    private final int HEAL_AMOUNT = 30;
    private final int EFFECT_DURATION = 5;
    /**
     * Constructs a CrimsonTear item, a consumable that applies a healing effect to the actor.
     */
    public CrimsonTear() {
        super("crimson tear", '*');
    }
    /**
     * Consumes the CrimsonTear, applying a healing effect to the actor and removing the item from the actor's inventory.
     *
     * @param actor the actor consuming the CrimsonTear
     * @return a string indicating the result of the consumption
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        actor.addStatusEffect(new HealingEffect(HEAL_AMOUNT, EFFECT_DURATION));
        actor.removeItemFromInventory(this);
        return this + " consumed by " + actor + ". " + actor + " hit points increase by " + HEAL_AMOUNT + ".";
    }
}
