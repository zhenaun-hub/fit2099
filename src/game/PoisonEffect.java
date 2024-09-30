package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.Location;

public class PoisonEffect extends StatusEffect {

    private final int DAMAGE_PER_TURN;
    private int remainingTurn;

    public PoisonEffect(int damagePerTurn, int duration, String name) {
        super(name);
        this.DAMAGE_PER_TURN = damagePerTurn;
        this.remainingTurn = duration;
    }

    public void tick (Location location, Actor actor) {
        if (remainingTurn > 0) {
            actor.hurt(DAMAGE_PER_TURN);
            remainingTurn--;
        }
        if (remainingTurn==0) {
            System.out.println(actor + " is no longer poisoned by " + this + ".");
            actor.removeStatusEffect(this);
        }

    }

}
