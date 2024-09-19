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
 * @version 2.0
 */
public class Floor extends Ground implements Burnable {
    /**
     * Constructor for the Floor class.
     * Registers the Floor ground as burnable within the BurnManager.
     */
    public Floor() {
        super('_', "Floor");
        BurnManager.registerBurnable("Floor", this);  // Register with BurnManager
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
        if (actor.hasCapability(Status.HOSTILE_TO_PLAYER)) {
            return false;
        } else return true;
    }

    /**
     * Burns the Floor at the specified location, replacing it with BurningGround for 5 turns.
     *
     * @param location the location where the burn effect occurs
     */
    @Override
    public void burn(Location location) {
        location.setGround(new BurningGround(this, 5));  // Burn walls but retain other properties
    }
}
