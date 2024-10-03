package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

import java.util.Random;
import java.util.function.Supplier;

/**
 * A class representing a graveyard in the game.
 * <p>
 * Graveyards are spawning grounds that can spawn actors at a certain chance.
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class Graveyard extends SpawningGround {
    /**
     * A supplier that provides new instances of actors to spawn.
     */
    private Supplier<Actor> spawnSupplier;

    /**
     * Constructs a {@code Graveyard} with the specified spawn chance and actor supplier.
     *
     * @param spawnChance   the probability of spawning an actor each turn (e.g., 0.2 for 20%)
     * @param spawnSupplier a supplier that provides instances of the actor to spawn
     */
    public Graveyard(double spawnChance, Supplier<Actor> spawnSupplier) {
        super('G', "Graveyard", spawnChance);
        this.spawnSupplier = spawnSupplier;
    }


    /**
     * Attempts to spawn an actor at the given location if the conditions are met.
     * <p>
     * An actor is spawned if a random number is less than the spawn chance and the location
     * does not already contain an actor.
     * </p>
     *
     * @param location the location where spawning is attempted
     */
    @Override
    public void spawnIfRequired(Location location) {
        Random rand = new Random();
        if (rand.nextDouble() < spawnChance && !location.containsAnActor()) {
            Actor newActor = spawnSupplier.get();
            location.addActor(newActor);
            System.out.println(newActor + " has spawned at " + location);
        }
    }
}
