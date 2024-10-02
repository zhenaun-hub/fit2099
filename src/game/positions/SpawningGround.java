package game.positions;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

public abstract class SpawningGround extends Ground implements Spawner {
    protected double spawnChance;

    public SpawningGround(char displayChar, String name, double spawnChance) {
        super(displayChar, name);
        this.spawnChance = spawnChance;
    }

    @Override
    public void tick(Location location) {
        super.tick(location);
        spawnIfRequired(location);
    }
}