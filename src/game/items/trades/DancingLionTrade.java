package game.items.trades;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.weapons.DivineBeastHead;

public class DancingLionTrade implements Trade {
    @Override
    public void execute(Actor actor) {
        //increase max health and mana
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 50);
        actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, 100);

        // Add Divine Beast Head to inventory
        actor.addItemToInventory(new DivineBeastHead());
    }

    @Override
    public String getRewardName() {
        return "Divine Beast Head";
    }
}
