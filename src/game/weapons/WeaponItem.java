package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.actions.AttackAction;
import game.actors.Ability;
import game.actors.PlayerStats;

import java.util.Random;

/**
 * Abstract class representing items that can be used as weapons.
 *
 * This class implements the {@link Weapon} interface and defines general weapon behaviors,
 * such as attacking a target, picking up the weapon if the actor has enough strength,
 * and listing possible actions for the weapon.
 * Modified by:
 * @author Zhen Aun Lim
 */
public abstract class WeaponItem extends Item implements Weapon {
    private static final float DEFAULT_DAMAGE_MULTIPLIER = 1.0f;
    private int damage;
    private int hitRate;
    private final String verb;
    private float damageMultiplier;
    private int strengthRequired;

    /**
     * Constructor.
     *
     * @param name        name of the item
     * @param displayChar character to use for display when item is on the ground
     * @param damage      amount of damage this weapon does
     * @param verb        verb to use for this weapon, e.g. "hits", "zaps"
     * @param hitRate     the probability/chance to hit the target.
     */
    public WeaponItem(String name, char displayChar, int damage, String verb, int hitRate, int strengthRequired) {
        super(name, displayChar, true);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
        this.damageMultiplier = DEFAULT_DAMAGE_MULTIPLIER;
        this.strengthRequired = strengthRequired;
    }

    /**
     * Attacks the target with the weapon.
     *
     * The weapon has a chance to miss depending on its hit rate. If the attack succeeds,
     * it reduces the target's health by the weapon's damage.
     *
     * @param attacker the actor performing the attack
     * @param target the actor being attacked
     * @param map the game map where the attack occurs
     * @return a description of the attack's result
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        if (!(rand.nextInt(100) < this.hitRate)) {
            return attacker + " misses " + target + ".";
        }

        target.hurt(Math.round(damage * damageMultiplier));

        return String.format("%s %s %s for %d damage", attacker, verb, target, damage);
    }

    /**
     * Returns the action to pick up the weapon if the actor has the required strength and capability.
     *
     * @param actor the actor attempting to pick up the weapon
     * @return a PickUpAction if the actor meets the requirements, null otherwise
     */
    @Override
    public PickUpAction getPickUpAction(Actor actor) {
        if (actor.hasCapability(Ability.CAN_WIELD_WEAPON) && actor.getAttribute(PlayerStats.STRENGTH) >= strengthRequired ) {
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
        if (otherActor.hasCapability(Ability.CAN_WIELD_WEAPON)) {
            String direction = location.toString();
            actions.add(new AttackAction(otherActor, direction, this));
        }
        return actions;
    }
}
