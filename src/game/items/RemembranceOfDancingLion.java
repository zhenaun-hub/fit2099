package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

public class RemembranceOfDancingLion extends Remembrance{
    public RemembranceOfDancingLion() {
        super("Remembrance of the Dancing Lion");
    }

    @Override
    public void applyTradeEffects(Actor actor) {
        // Increase max health and mana
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 50);
        actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, 100);
        // Add Divine Beast Head to inventory
        //actor.addItemToInventory(new DivineBeastHead());
    }
}
