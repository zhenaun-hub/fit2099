package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.actors.effects.PoisonEffect;
import game.actors.Status;

import java.util.Random;

/**
 * An intrinsic weapon representing a stinging attack that can poison targets.
 * <p>
 * {@code StingAttack} is used by Man-flies and deals damage with a chance to poison the target.
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class StingAttack extends IntrinsicWeapon {
    /**
     * The chance of applying poison to the target (e.g., 0.5 for 50%).
     */
    public static final double POISON_CHANCE = 0.5;

    /**
     * The damage inflicted by the poison each turn.
     */
    public static final int POISON_DAMAGE = 10;

    /**
     * The duration of the poison effect in turns.
     */
    public static final int POISON_DURATION = 2;

    /**
     * Constructs a {@code StingAttack} with predefined damage, verb, and hit rate.
     */
    public StingAttack() {
        super(20, "stings", 25);
    }


    /**
     * Attacks the target and applies a poison effect with a certain chance.
     *
     * @param attacker the actor performing the attack
     * @param target   the actor being attacked
     * @param map      the map where the attack occurs
     * @return a description of the attack result
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);

        // Check for poison chance and if the target is not poison-resistant
        if (new Random().nextDouble() < POISON_CHANCE && !target.hasCapability(Status.POISON_RESISTANT)) {
            PoisonEffect poisonEffect = new PoisonEffect(POISON_DAMAGE, POISON_DURATION, "Sting Attack Poison");
            target.addStatusEffect(poisonEffect);
            result += System.lineSeparator() + target + " is poisoned!";
        }

        return result;
    }
}
