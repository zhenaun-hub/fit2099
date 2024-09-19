package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;

/**
 * A class representing a burning ground that deals damage to actors standing on it.
 * The ground burns for a specified number of turns before reverting to its original state.
 *
 * Created by:
 * @author Zhen Aun Lim
 * Modified by;
 * @author James Lay
 * @version 1.0
 */
public class BurningGround extends Ground {
    private Ground originalGround;
    private int turnsLeft;
    /**
     * The amount of damage dealt to actors standing on the burning ground per tick.
     */
    private static final int BURN_DAMAGE = 5;

    /**
     * Constructor for creating a burning ground.
     *
     * @param originalGround the original ground that will be restored once the fire is extinguished.
     * @param turnsLeft the number of turns the ground will burn.
     */
    public BurningGround(Ground originalGround, int turnsLeft) {
        super('w',"Burning Ground");
        this.originalGround = originalGround;
        this.turnsLeft = turnsLeft;
    }


    /**
     * Processes each turn's logic for the burning ground, including applying burn damage
     * to any actor standing on it and reducing the remaining burn duration.
     *
     * @param location the location of the burning ground.
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        turnsLeft--;

        if (location.containsAnActor()) {
            Actor actor = location.getActor();
            if (!actor.hasCapability(Status.FIRE_RESISTANT)) {
                actor.hurt(BURN_DAMAGE);
                System.out.println(actor + " takes " + BURN_DAMAGE + " burn damage.");
            }
        }

        if (turnsLeft == 0) {
            location.setGround(originalGround);
        }
    }

    /**
     * Determines whether an actor can enter the burning ground.
     * The result depends on the original ground's properties.
     *
     * @param actor the actor trying to enter the ground.
     * @return true if the actor can enter, false otherwise.
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return originalGround.canActorEnter(actor);
    }

    /**
     * Determines whether the burning ground blocks thrown objects.
     * The result depends on the original ground's properties.
     *
     * @return true if the ground blocks thrown objects, false otherwise.
     */

    @Override
    public boolean blocksThrownObjects() {
        return originalGround.blocksThrownObjects();
    }
}
