package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

import java.util.Random;

/**
 * Class representing a Stomp Attack.
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class StompAttack extends IntrinsicWeapon {
    private static final int STOMP_DAMAGE = 100;
    private static final int EXPLOSION_CHANCE = 10; // 10% chance


    /**
     * Constructor for StompAttack.
     *
     * The Stomp Attack deals 100 damage with a 5% hit rate and has a 10% chance of causing an explosion.
     */
    public StompAttack() {
        super(STOMP_DAMAGE, "stomps",5);
    }

    /**
     * Performs the stomp attack on the target and has a chance to trigger an explosion.
     *
     * @param attacker The actor performing the stomp attack.
     * @param target The target actor being attacked.
     * @param map The game map where the attack is taking place.
     * @return A description of the attack result, including whether an explosion was triggered.
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);

        // 10% chance to trigger explosion effect
        Random random = new Random();
        if (random.nextInt(100) < EXPLOSION_CHANCE) {
            result += "\n" + attacker + "'s stomp attack results in a shockwave in the surrounding areas!";

            ExplosionEffect explosion = new ExplosionEffect();
            explosion.triggerExplosionEffect(map.locationOf(attacker));
        }
        return result;

    }


}
