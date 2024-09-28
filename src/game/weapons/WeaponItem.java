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
import game.weapons.weaponarts.WeaponArt;

import java.util.Random;

/**
 * Abstract class representing items that can be used as weapons.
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
    private WeaponArt weaponArt;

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

    //Second constructor for weapon items that have weapon arts
    /**
     * Constructor.
     *
     * @param name        name of the item
     * @param displayChar character to use for display when item is on the ground
     * @param damage      amount of damage this weapon does
     * @param verb        verb to use for this weapon, e.g. "hits", "zaps"
     * @param hitRate     the probability/chance to hit the target.
     * @param strengthRequired the strength required to wield the weapon
     * @param damageMultiplier the multiplier for the weapon's damage
     * @param weaponArt the weapon art that the weapon has
     */
    public WeaponItem(String name, char displayChar, int damage, String verb, int hitRate, int strengthRequired, float damageMultiplier, WeaponArt weaponArt) {
        super(name, displayChar, true);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
        this.damageMultiplier = damageMultiplier;
        this.strengthRequired = strengthRequired;
        this.weaponArt = weaponArt;
    }

    /**
     * Attacks the target with the weapon.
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
        String result = "";

        if (!(rand.nextInt(100) < this.hitRate)) {
            // Activate weapon art if the weapon has one
            if (weaponArt != null) {
                result = weaponArt.applyEffect(attacker, target);
            }
            return attacker + " misses " + target + "." + "\n" + result ;
        }

        target.hurt(Math.round(damage * damageMultiplier));

        if (weaponArt != null) {
            result = weaponArt.applyEffect(attacker, target);
        }
        return String.format("%s %s %s for %d damage", attacker, verb, target, damage) + "\n" + result;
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
     * If the actor has the required capability, an attack action is added to the list.
     *
     * @param otherActor the actor holding or interacting with the weapon
     * @param location the location of the weapon
     * @return the list of allowable actions for this weapon
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = new ActionList();
        actions.add(new AttackAction(otherActor, location.toString(), this));
//        if (otherActor.hasCapability(Ability.CAN_WIELD_WEAPON)) {
//            String direction = location.toString();
//            actions.add(new AttackAction(otherActor, direction, this));
//            return actions;
//        }
        return actions;
    }
}
