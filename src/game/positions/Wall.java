package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A class representing a wall that cannot be entered by any actor.
 * The wall is also burnable and transforms into BurningGround when burned,
 * but it retains its non-traversable property.
 *
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @version 2.0
 */
public class Wall extends Ground implements Burnable {
    /**
     * Constructor for the Wall class.
     * Registers the Wall ground as burnable within the BurnManager.
     */
    public Wall() {
        super('#', "Wall");
        BurnManager.registerBurnable("Wall", this);  // Register with BurnManager
    }

    /**
     * Determines that no actor can enter the wall.
     *
     * @param actor the actor attempting to enter
     * @return false, as the wall cannot be entered
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }

    /**
     * Burns the wall at the specified location, replacing it with BurningGround for 5 turns.
     *
     * @param location the location where the burn effect occurs
     */
    @Override
    public void burn(Location location) {
        location.setGround(new BurningGround(this,5));  // Burn walls but retain other properties
    }
}
