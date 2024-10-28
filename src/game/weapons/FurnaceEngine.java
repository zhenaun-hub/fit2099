package game.weapons;


import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actors.Status;

/**
 * Represents the Furnace Engine weapon.
 * <p>
 * The Furnace Engine is a powerful weapon with a high-damage stomp attack that includes an explosion effect.
 * When used by an actor, it may cause collateral damage to surrounding areas and burn the ground.
 * </p>
 *
 * Created by:
 * @ author Zhen Aun Lim
 * @ version 1.0
 */
public class FurnaceEngine extends WeaponItem {
    /**
     * Constructor for Furnace Engine.
     * <p>
     * Initializes the Furnace Engine with a specific name, display character, base damage, and hit rate.
     * It also adds an explosion effect that applies additional area damage and may burn the ground.
     * </p>
     */
    public FurnaceEngine() {
        super("Furnace Engine", 'E', 100, "stomps", 5);
        // Add explosion effect
        addAttackEffect(new ExplosionEffect(50, 10, true));
    }

    /**
     * Returns the list of actions allowed with this weapon.
     * <p>
     * If the actor holding this weapon is hostile to the player, an attack action is added to the allowable actions.
     * </p>
     *
     * @param otherActor The actor holding or interacting with the weapon.
     * @param location The location of the weapon on the map.
     * @return An {@code ActionList} containing allowable actions for this weapon.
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
