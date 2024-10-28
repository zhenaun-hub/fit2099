package game.weapons;


import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actors.Status;

/**
 * Represents the Furnace Engine weapon.
 */
public class FurnaceEngine extends WeaponItem {
    /**
     * Constructor for Furnace Engine.
     */
    public FurnaceEngine() {
        super("Furnace Engine", 'E', 100, "stomps", 90);
        // Add explosion effect
        addAttackEffect(new ExplosionEffect(50, 90, true));
    }

    /**
     * Returns the list of actions allowed with this weapon.
     *
     * If the actor has the required capability, an attack action is added to the list.
     *
     * @param otherActor the actor holding or interacting with the weapon
     * @param location the location of the weapon
     * @return the list of allowable actions for this weapon
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_PLAYER)) {
            String direction = location.toString();
            actions.add(new AttackAction(otherActor, direction, this));
        }
        return actions;
    }
}
