package game.weapons.weaponarts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

public class LifeSteal extends WeaponArt {
    private static final int HEAL_AMOUNT = 20;

    public LifeSteal(){
        super(10);
    }

    @Override
    public String applyEffect(Actor actor, Actor target, GameMap map){
        if (actor.getAttribute(BaseActorAttributes.MANA) >= getManaCost()){
            actor.heal(HEAL_AMOUNT);
            actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.DECREASE, getManaCost());
            return effectDescription(actor, target);
        }
        return "";
    }

    @Override
    public String effectDescription(Actor attacker, Actor target){
        return "Attacking " + target + " heals " + attacker + ".";
    }
}
