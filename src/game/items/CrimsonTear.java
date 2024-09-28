package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

public class CrimsonTear extends SingleUseConsumable {
    private final int HEAL_AMOUNT = 30;
    /**
     * Constructor to create a single-use consumable item.
     *
     */
    public CrimsonTear() {
        super("crimson tear", '*');
    }
    @Override
    public String consume(Actor actor) {
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEAL_AMOUNT);
        actor.removeItemFromInventory(this);
        return this + " consumed by " + actor + ". " + actor + " hit points increase by " + HEAL_AMOUNT + ".";
    }
}
