package game.positions;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
/**
 * An abstract class representing a ground that can spawn actors.
 * <p>
 * {@code SpawningGround} extends {@code Ground} and implements the {@code Spawner} interface,
 * providing a base for grounds that have spawning capabilities.
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public abstract class SpawningGround extends Ground implements Spawner {
    /**
     * The probability of spawning an actor each turn.
     */
    protected double spawnChance;

    /**
     * Constructs a {@code SpawningGround} with the specified display character, name, and spawn chance.
     *
     * @param displayChar the character used to represent this ground on the display
     * @param name        the name of the ground
     * @param spawnChance the probability of spawning an actor each turn
     */
    public SpawningGround(char displayChar, String name, double spawnChance) {
        super(displayChar, name);
        this.spawnChance = spawnChance;
    }


    /**
     * Attempts to spawn an actor each turn.
     *
     * @param location the location of the ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        spawnIfRequired(location);
    }
}