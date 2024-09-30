package game.actors.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

public class HealingEffect extends StatusEffect {
    private static final int DURATION = 5;
    private int turnsLeft = DURATION;
    private int healAmount;
    public HealingEffect(int healAmount) {
        super("Healing Effect");
        this.healAmount = healAmount;
    }

    @Override
    public void tick(Location location, Actor actor) {
        super.tick(location, actor);
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, healAmount);
        turnsLeft--;
        if (turnsLeft <= 0) {
            actor.removeStatusEffect(this);
        }
    }
}
