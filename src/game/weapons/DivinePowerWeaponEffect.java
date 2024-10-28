package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.weapons.divinepowers.DivinePower;
import game.weapons.divinepowers.DivinePowerManager;

/**
 * Represents a weapon effect that applies divine powers during attacks.
 * <p>
 * The {@code DivinePowerWeaponEffect} is an implementation of {@code AttackEffect}
 * that uses a {@code DivinePowerManager} to activate divine powers during an attack.
 * Each instance of this effect is initialized with a starting {@code DivinePower}, allowing
 * the actor to transition through different divine abilities.
 * </p>
 *
 * Created by:
 * @ author Zhen Aun Lim
 * @ version 1.0
 */
public class DivinePowerWeaponEffect implements AttackEffect {
    private final DivinePowerManager divinePowerManager;

    /**
     * Constructor for DivinePowerWeaponEffect.
     *
     * @param divinePower The initial divine power to set in the manager.
     */
    public DivinePowerWeaponEffect(DivinePower divinePower) {
        this.divinePowerManager = new DivinePowerManager(divinePower);
    }

    /**
     * Applies the divine power effect during an attack.
     * <p>
     * Activates the current divine power associated with the attacker, potentially altering
     * the target or surroundings based on the divine effect.
     * </p>
     *
     * @param attacker The actor performing the attack.
     * @param target   The target actor being attacked.
     * @param map      The game map where the attack occurs.
     */
    @Override
    public void applyEffect(Actor attacker, Actor target, GameMap map) {
        divinePowerManager.activatePower(attacker, target, map);
    }

}
