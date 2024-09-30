package game.actors.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

public class MaxStatEffect extends StatusEffect {
    private int turnsLeft;
    private final int DURATION;
    private final Integer HEALTH_INCREASE;
    private final Integer MANA_INCREASE;

    /**
     * Constructor for a dynamic max stat effect with configurable duration.
     *
     * @param healthIncrease the amount to increase maximum health (can be null)
     * @param manaIncrease   the amount to increase maximum mana (can be null)
     * @param duration       how long the effect lasts in turns
     */
    public MaxStatEffect(Integer healthIncrease, Integer manaIncrease, int duration) {
        super("Temporary Max Stat Increase");
        this.turnsLeft = duration;
        this.DURATION = duration;
        this.HEALTH_INCREASE = healthIncrease;
        this.MANA_INCREASE = manaIncrease;
    }

    @Override
    public void tick(Location location, Actor actor) {
        super.tick(location, actor);

        // Apply the stat increases only on the first tick
        if (turnsLeft == DURATION) {
            if (HEALTH_INCREASE != null) {
                actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEALTH_INCREASE);
            }
            if (MANA_INCREASE != null) {
                actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MANA_INCREASE);
            }
        }

        turnsLeft--;

        // When duration is over, revert the stat changes and remove the effect
        if (turnsLeft <= 0) {
            if (HEALTH_INCREASE != null) {
                actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.DECREASE, HEALTH_INCREASE);
            }
            if (MANA_INCREASE != null) {
                actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.DECREASE, MANA_INCREASE);
            }
            actor.removeStatusEffect(this);
        }
    }
}
