package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;

/**
 * Class representing the poison status effect applied to an actor.
 */
public class PoisonStatusEffect extends StatusEffect {
    private int damagePerTurn;
    private int remainingDuration;

    /**
     * Constructor.
     *
     * @param damagePerTurn     Damage dealt to the actor each turn.
     * @param duration          Number of turns the poison effect lasts.
     */
    public PoisonStatusEffect(int damagePerTurn, int duration) {
        super("Poison");
        this.damagePerTurn = damagePerTurn;
        this.remainingDuration = duration;
    }

    /**
     * Applies the poison effect to the actor each turn.
     *
     * @param location The location where the actor is currently standing.
     * @param actor    The actor holding the status effect.
     */
    @Override
    public void tick(Location location, Actor actor) {
        actor.hurt(damagePerTurn);
        remainingDuration--;
        System.out.println(actor + " takes " + damagePerTurn + " poison damage. (" + remainingDuration + " turns remaining)");

        if (remainingDuration <= 0) {
            actor.removeStatusEffect(this);
            actor.removeCapability(Status.POISONED);
            System.out.println(actor + " is no longer poisoned.");
        }
    }
}