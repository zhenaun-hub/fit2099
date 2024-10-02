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
    private Supplier<Actor> spawnSupplier;

    public Graveyard(double spawnChance, Supplier<Actor> spawnSupplier) {
        super('G', "Graveyard", spawnChance);
        this.spawnSupplier = spawnSupplier;
    }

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
