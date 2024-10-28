package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

import java.util.Random;

public class BlackKnife extends IntrinsicWeapon {
    private static final int DAMAGE = 50;
    private static final String VERB = "stabs";
    private final int bladeOfDeathEffectChance = 50;

    public BlackKnife() {
        super(DAMAGE, VERB);
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        Display display = new Display();

        if (!(rand.nextInt(100) < this.hitRate)) {
            return attacker + " misses " + target + ".";
        }

        int blackKnifeDamage = target.getAttribute(BaseActorAttributes.HEALTH)/2;

        if (!(rand.nextInt(100) < this.bladeOfDeathEffectChance)){
            target.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.UPDATE, blackKnifeDamage);
            display.println(attacker + " inflicts blade of death effect on " + target + " and deals " + blackKnifeDamage + " damage");
        }

        target.hurt(damage);

        return String.format("%s %s %s for %d damage", attacker, verb, target, damage);
    }
}
