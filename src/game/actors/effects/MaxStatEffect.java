package game.actors.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;
/**
 * Represents a temporary status effect that increases an actor's maximum health and/or mana
 * for a specified duration. After the duration ends, the stat increases are reverted, and the effect is removed.
 *
 * Created by:
 * @author James Lay
 */
public class MaxStatEffect extends StatusEffect {
    private int turnsLeft;
    private final int DURATION;
    private final Integer HEALTH_INCREASE;
    private final Integer MANA_INCREASE;

    /**
     * Constructs a MaxStatEffect that temporarily increases maximum health and/or mana.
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
    /**
     * Applies the stat increases when the effect begins and reverts them when the duration ends.
     * The effect's duration is decreased each turn.
     *
     * @param location the location of the actor
     * @param actor    the actor affected by the max stat effect
     */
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
