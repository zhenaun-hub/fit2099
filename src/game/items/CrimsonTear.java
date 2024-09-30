package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.effects.HealingEffect;

public class CrimsonTear extends SingleUseConsumable {
    private final int HEAL_AMOUNT = 30;
    private final int EFFECT_DURATION = 5;
    /**
     * Constructor to create a single-use consumable item.
     *
     */
    public CrimsonTear() {
        super("crimson tear", '*');
    }
    @Override
    public String consume(Actor actor) {
        actor.addStatusEffect(new HealingEffect(HEAL_AMOUNT, EFFECT_DURATION));
        actor.removeItemFromInventory(this);
        return this + " consumed by " + actor + ". " + actor + " hit points increase by " + HEAL_AMOUNT + ".";
    }
}
