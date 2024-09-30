package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.enemies.Scarab;

import java.util.List;
import java.util.Random;

/**
 * A class that represents a random puddle of water.
 * Created by:
 * @author Adrian Kristanto
 * Modified by: James Lay
 *
 */
public class Puddle extends ConsumableGround {
    private final int MANA_AMOUNT = 5;
    private final double SPAWN_CHANCE = 0.1;

    public Puddle() {
        super("Puddle", '~');
    }

    @Override
    public String consume(Actor actor) {
        actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MANA_AMOUNT);
        String result = this + " consumed by " + actor + ". Mana is increased by " + MANA_AMOUNT;

//        Random rand = new Random();
//        if (rand.nextDouble() <= SPAWN_CHANCE) {
//            result += spawnScarab(actor);
        return result;
    }

    private String spawnScarab(Actor actor, GameMap map) {
        Location actorLocation = map.locationOf(actor);
        // get adjacent locations
        List<Location> adjacentLocations = actorLocation.getExits().stream()
                .map(Exit::getDestination)
                .toList();
        List<Location> freeLocations = adjacentLocations.stream().filter(location -> !location.containsAnActor() && location.canActorEnter(actor))
                .toList();

        if (!freeLocations.isEmpty()) {
            Random rand = new Random();
            Location spawnLocation = freeLocations.get(rand.nextInt(freeLocations.size()));
            // Spawn the scarab
            Scarab scarab = new Scarab();
            map.addActor(scarab, spawnLocation);
            return "A Scarab has spawned at " + spawnLocation;
        }
        return "No space for the Scarab to spawn.";
    }
}
