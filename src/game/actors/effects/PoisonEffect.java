package game.actors.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Class that represents a PoisonEffect
 * This class extends StatusEffect
 * Created by:
 * @author Noah Rodriguez
 */
public class PoisonEffect extends StatusEffect {

    private final int DAMAGE_PER_TURN;
    private int remainingTurn;
    private final Display display = new Display();

    /**
     * Constructor for poison effect.
     * @param damagePerTurn how much damage it will hurt the actor per turn
     * @param remainingTurn how many ticks tie poison will last for
     * @param name name of the particular poison effect
     */
    public PoisonEffect(int damagePerTurn, int remainingTurn, String name) {
        super(name);
        this.DAMAGE_PER_TURN = damagePerTurn;
        this.remainingTurn = remainingTurn;
    }

    /**
     * If there are still remaining turns, then hur the actor by the amount given
     * in the parameter and reduce the turn remaining by 1. If there are no turns remaining,
     * then remove the status effect from actor.
     *
     * @param location the location where the actor with the status effect is currently standing
     * @param actor the actor holding the status effect
     */
    @Override
    public void tick (Location location, Actor actor) {
        if (location == null) {
            return;
        }
        if (remainingTurn > 0) {
            actor.hurt(DAMAGE_PER_TURN);
            if (!actor.isConscious()) {
                actor.removeStatusEffect(this);
                actor.unconscious(location.map());
                return;
            } else {
                remainingTurn--;
            }
        }
        if (remainingTurn == 0) {
            display.println(actor + " is no longer poisoned by " + this + ".");
            actor.removeStatusEffect(this);
        }
    }



}
