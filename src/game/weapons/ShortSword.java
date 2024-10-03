package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actors.Ability;
import game.actors.PlayerStats;
import game.actors.Status;
import game.weapons.weaponarts.WeaponArt;
import edu.monash.fit2099.engine.items.PickUpAction;

/**
 * Class representing a Short Sword weapon.
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 * Modified by:
 * @author iama0001
 */
public class ShortSword extends WeaponItem {
    private final int strengthRequired = 10;
    /**
     * Constructor for the Short Sword.
     * <p>
     * The Short Sword deals 100 damage, has a hit rate of 75%, and requires a minimum of 10 strength to wield.
     */
    public ShortSword() {
        super("Short Sword", '!', 100, "slashes", 75);
    }

    /**
     * Constructor for the Short Sword with a weapon art.
     * <p>
     * The Short Sword deals 100 damage, has a hit rate of 75%, and requires a minimum of 10 strength to wield.
     * The Short Sword has a weapon art that can be used.
     *
     * @param weaponArt the weapon art that the Short Sword has
     */
    public ShortSword(WeaponArt weaponArt) {
        super("Short Sword", '!', 100, "slashes", 75, 10, weaponArt);
    }

    /**
     * Returns the action to pick up the weapon if the actor meets the requirements.
     *
     * @param actor the actor attempting to pick up the weapon
     * @return a PickUpAction if the actor meets the requirements, null otherwise
     */
    @Override
    public PickUpAction getPickUpAction(Actor actor) {
        if (actor.hasCapability(Ability.CAN_WIELD_WEAPON) && actor.getAttribute(PlayerStats.STRENGTH) >= strengthRequired) {
            return new PickUpAction(this);
        } else {
            return null;
        }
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
