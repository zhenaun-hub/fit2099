package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;

/**
 * A class that represents the floor inside a building.
 * The floor is burnable and will transform into BurningGround when burned.
 * The floor also restricts certain actors, such as those with HOSTILE_TO_PLAYER status, from entering.
 *
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author Zhen Aun Lim
 * @author James Lay
 * @version 2.0
 */
public class Floor extends Ground {
    /**
     * Constructor for the Floor class.
     * Registers the Floor ground as burnable within the BurnManager.
     */
    public Floor() {
        super('_', "Floor");
        this.addCapability(Surface.BURNABLE);
    }

    /**
     * Determines whether an actor can enter this floor tile.
     * Actors with the HOSTILE_TO_PLAYER status are not allowed to enter.
     *
     * @param actor the actor attempting to enter
     * @return true if the actor can enter, false otherwise
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        if (actor.hasCapability(Status.CANNOT_ENTER_FLOOR)) {
            return false;
        } else return true;
    }
}
