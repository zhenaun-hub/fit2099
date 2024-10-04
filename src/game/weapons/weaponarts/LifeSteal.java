package game.weapons.weaponarts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A weapon art that heals the actor when attacking.
 * Consumes 10 mana each time the weapon art is used.
 * Created by:
 * @author iama0001
 */
public class LifeSteal extends WeaponArt {
    private static final int HEAL_AMOUNT = 20;

    /**
     * Constructor.
     */
    public LifeSteal(){
        super(10);
    }

    /**
     * Apply the effect of the weapon art.
     *
     * @param actor the actor using the weapon art
     * @param target the target actor that is being attacked
     * @param map the map where the weapon art is used
     * @return a string describing the effect of the weapon art
     */
    @Override
    public String applyEffect(Actor actor, Actor target, GameMap map){
        String resultWithNoWeaponArt = "";

        if (actor.getAttribute(BaseActorAttributes.MANA) >= getManaCost()){
            actor.heal(HEAL_AMOUNT);
            actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.DECREASE, getManaCost());
            return effectDescription(actor, target);
        }
        return resultWithNoWeaponArt;
    }

    /**
     * Return a string describing the effect of the weapon art.
     *
     * @param attacker the actor using the weapon art
     * @param target the target actor that is being attacked
     * @return a string describing the effect of the weapon art
     */
    @Override
    public String effectDescription(Actor attacker, Actor target){
        return "Attacking " + target + " heals " + attacker + ".";
    }
}
