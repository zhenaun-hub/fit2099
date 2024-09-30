package game.actors.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

public class HealingEffect extends StatusEffect {
    private int turnsLeft;
    private final int HEAL_AMOUNT;

    public HealingEffect(int healAmount, int duration) {
        super("Healing Effect");
        this.HEAL_AMOUNT = healAmount;
        this.turnsLeft = duration;
    }

    @Override
    public void tick(Location location, Actor actor) {
        super.tick(location, actor);
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEAL_AMOUNT);
        System.out.println("test");
        turnsLeft--;
        if (turnsLeft <= 0) {
            actor.removeStatusEffect(this);
        }
    }
}
