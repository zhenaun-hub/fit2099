package game.actors.memento;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.actors.PlayerStats;
import game.actors.Snapshot;
import game.actors.Status;

public class PlayerMementoData implements MementoData {
    @Override
    public void saveState(Actor actor, Snapshot snapshot) {
        if (actor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            snapshot.save("health", actor.getAttribute(BaseActorAttributes.HEALTH));
            snapshot.save("mana", actor.getAttribute(BaseActorAttributes.MANA));
            snapshot.save("strength", actor.getAttribute(PlayerStats.STRENGTH));
        }
    }

    @Override
    public void restoreState(Actor actor, Snapshot snapshot) {
        if (actor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            Integer savedHealth = (Integer) snapshot.get("health");
            Integer savedMana = (Integer) snapshot.get("mana");
            Integer savedStrength = (Integer) snapshot.get("strength");

            if (savedHealth != null) {
                actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.UPDATE, savedHealth);
            }
            if (savedMana != null) {
                actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.UPDATE, savedMana);
            }
            if (savedStrength != null) {
                actor.modifyAttribute(PlayerStats.STRENGTH, ActorAttributeOperations.UPDATE, savedStrength);
            }
        }
    }
}
