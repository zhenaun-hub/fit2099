package game.actors.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

public class MaxStatEffect extends StatusEffect {
    private static final int DURATION = 10;
    private int turnsLeft = DURATION;
    private int healthIncrease;
    private int manaIncrease;

    public MaxStatEffect(int healthIncrease, int manaIncrease) {
        super("Temporary Max Stat Increase");
        this.healthIncrease = healthIncrease;
        this.manaIncrease = manaIncrease;
    }

    @Override
    public void tick(Location location, Actor actor) {
        super.tick(location, actor);

        if (turnsLeft == DURATION) {
            actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, healthIncrease);
            actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, manaIncrease);
        }
        turnsLeft--;

        if (turnsLeft <= 0) {
            actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.DECREASE, healthIncrease);
            actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.DECREASE, manaIncrease);
            actor.removeStatusEffect(this);
        }
    }
}
