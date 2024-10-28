package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.effects.PoisonEffect;
import game.actors.Status;

/**
 * Class that represents a PoisonSwamp object
 * A PoisonSwamp is a ground in the map that poisons the actor if they are not resistant to poison
 * Created by:
 * @author Noah Rodriguez
 */
public class PoisonSwamp extends Ground {

    private static final int POISON_DAMAGE = 5;
    private static final int POISON_DURATION = 3;
    private static final String POISON_SWAMP_NAME = "Poison Swamp";

    /**
     * Constructor for the PoisonSwamp class.
     * Sets display character and name
     */
    public PoisonSwamp() {
        super('+', "Poison Swamp");

    }

    /**
     * Tick method activates when an actor is in a poison swamp.
     * Checks if actor is POISON_RESISTANT, if not a new instance of poison effect is created
     * and applied to the user. User will take 5 damage for 3 ticks.
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        if (location.containsAnActor()) {
            Actor actor = location.getActor();
            if (!actor.hasCapability(Status.POISON_RESISTANT)) {
                PoisonEffect poisonEffect = new PoisonEffect(POISON_DAMAGE,POISON_DURATION,POISON_SWAMP_NAME);
                actor.addStatusEffect(poisonEffect);
            }


        }
    }
}
