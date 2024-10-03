package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.actors.effects.PoisonEffect;
import game.actors.Status;

import java.util.Random;

public class StingAttack extends IntrinsicWeapon {
    public static final double POISON_CHANCE = 0.5;
    public static final int POISON_DAMAGE = 10;
    public static final int POISON_DURATION = 2;

    public StingAttack() {
        super(20, "stings", 25);
    }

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
