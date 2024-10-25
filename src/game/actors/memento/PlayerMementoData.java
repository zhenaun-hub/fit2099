package game.actors.memento;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.PlayerStats;
import game.actors.Snapshot;
import game.actors.Status;

import java.util.Map;

/**
 * Implementation of MementoData that handles saving and restoring state for player characters.
 * Specifically designed to store attributes such as health, mana, and strength for hostile actors.
 *
 * Created by:
 * @author James Lay
 */
public class PlayerMementoData implements MementoData {
    /**
     * Saves the state of the player (hostile actor) to the provided snapshot.
     * Stores health, mana, and strength attributes.
     *
     * @param actor the actor whose state is being saved
     * @param snapshot the snapshot to store the actor's state
     */
    @Override
    public void saveState(Actor actor, Snapshot snapshot, GameMap map) {
        if (actor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            snapshot.save("health", actor.getAttribute(BaseActorAttributes.HEALTH));
            snapshot.save("mana", actor.getAttribute(BaseActorAttributes.MANA));
            snapshot.save("strength", actor.getAttribute(PlayerStats.STRENGTH));

            Location location = map.locationOf(actor);
            snapshot.save("locationX", location.x());
            snapshot.save("locationY", location.y());
        }
    }

    /**
     * Restores the player's state from the saved snapshot.
     * Restores health, mana, and strength attributes.
     *
     * @param actor the actor whose state is being restored
     * @param snapshot the snapshot containing the saved state
     */
    @Override
    public void restoreState(Actor actor, Snapshot snapshot, GameMap map) {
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

            Integer savedLocationX = (Integer) snapshot.get("locationX");
            Integer savedLocationY = (Integer) snapshot.get("locationY");
            if (savedLocationX != null && savedLocationY != null) {
                Location currentLocation = map.locationOf(actor);
                currentLocation.map().moveActor(actor, currentLocation.map().at(savedLocationX, savedLocationY));
                System.out.println("Moved " + currentLocation.map().at(savedLocationX, savedLocationY));
            }
        }
    }
}
