package game.actors.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;
/**
 * Represents a healing status effect that restores an actor's health over time.
 * The effect lasts for a certain number of turns, during which the actor's health is increased
 * by a specified amount each turn. When the effect duration ends, it is automatically removed from the actor.
 *
 * Created by:
 * @author James Lay
 */
public class HealingEffect extends StatusEffect {
    private int turnsLeft;
    private final int HEAL_AMOUNT;
    /**
     * Constructs a HealingEffect that restores health over time.
     *
     * @param healAmount the amount of health to restore per turn
     * @param duration   the number of turns the effect will last
     */
    public HealingEffect(int healAmount, int duration) {
        super("Healing Effect");
        this.HEAL_AMOUNT = healAmount;
        this.turnsLeft = duration;
    }
    /**
     * Applies the healing effect to the actor each turn, reducing the remaining duration of the effect.
     * Once the effect's duration has ended, it is removed from the actor.
     *
     * @param location the location of the actor
     * @param actor    the actor affected by the healing effect
     */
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
