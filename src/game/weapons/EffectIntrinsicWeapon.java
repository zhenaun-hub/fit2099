package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

import java.util.ArrayList;
import java.util.List;

/**
 * Class representing an intrinsic weapon that can apply attack effects.
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */

public class EffectIntrinsicWeapon extends IntrinsicWeapon {
    private List<AttackEffect> attackEffects = new ArrayList<>();

    /**
     * Constructor with custom hit rate.
     *
     * @param damage  damage to health
     * @param verb    a word that will be printed in the action, e.g., "punches"
     * @param hitRate the intrinsic weapon's chance to hit
     */
    public EffectIntrinsicWeapon(int damage, String verb, int hitRate) {
        super(damage, verb, hitRate);
    }

    /**
     * Constructor with default hit rate.
     *
     * @param damage damage to health
     * @param verb   a word that will be printed in the action, e.g., "punches"
     */
    public EffectIntrinsicWeapon(int damage, String verb) {
        super(damage, verb);
    }

    /**
     * Attacks the target and applies any attached attack effects.
     *
     * @param attacker the actor who performed the attack
     * @param target   the actor who is the target of the attack
     * @param map      the map on which the attack was executed
     * @return the description once the attack is done
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);

        // Apply attack effects
        for (AttackEffect effect : attackEffects) {
            effect.applyEffect(attacker, target, map);
        }

        return result;
    }

    /**
     * Adds an attack effect to this weapon.
     *
     * @param effect The attack effect to add.
     */
    public void addAttackEffect(AttackEffect effect) {
        attackEffects.add(effect);
    }

    /**
     * Removes an attack effect from this weapon.
     *
     * @param effect The attack effect to remove.
     */
    public void removeAttackEffect(AttackEffect effect) {
        attackEffects.remove(effect);
    }
}
