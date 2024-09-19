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


    /**
     * Constructor.
     *
     * @param name        name of the item
     * @param displayChar character to use for display when item is on the ground
     * @param damage      amount of damage this weapon does
     * @param verb        verb to use for this weapon, e.g. "hits", "zaps"
     * @param hitRate     the probability/chance to hit the target.
     */
    public WeaponItem(String name, char displayChar, int damage, String verb, int hitRate) {
        super(name, displayChar, true);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
        this.damageMultiplier = DEFAULT_DAMAGE_MULTIPLIER;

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

        int finalDamage = Math.round(damage * damageMultiplier);

        target.hurt(finalDamage);

        return String.format("%s %s %s for %d damage", attacker, verb, target, finalDamage);
    }


}
