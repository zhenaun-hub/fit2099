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
 * A class that represents a random puddle of water that can be consumed by actors to regain mana.
 * The puddle has a 10% chance of spawning a Scarab upon consumption.
 * <p>
 * When consumed, the actor's mana increases by a fixed amount, and there is a small chance
 * that a Scarab enemy will spawn in a nearby location if space is available.
 * </p>
 *
 * Created by:
 * @author Adrian Kristanto
 * Modified by: James Lay, Noah Rodriguez
 *
 */
public class Puddle extends ConsumableGround {
    private final int MANA_AMOUNT = 5;
    private final double SPAWN_CHANCE = 0.1;


    /**
     * Constructor for the Puddle class.
     * Initialises the puddle with a specific name and display character.
     * Add capability of surface water
     */
    public Puddle() {
        super("Puddle", '~');
        this.addCapability(Surface.WATER);
    }
    /**
     * Consumes the puddle, increasing the actor's mana by a specified amount.
     *
     * @param actor The actor that consumes the puddle.
     * @return A string describing the result of the consumption.
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MANA_AMOUNT);
        String result = this + " consumed by " + actor + ". Mana is increased by " + MANA_AMOUNT;
        Random random = new Random();
        if (random.nextDouble() <= SPAWN_CHANCE) {
            result += "\n" + spawnScarab(actor, map);
        }
        return result;
    }
    /**
     * Attempts to spawn a Scarab enemy in one of the adjacent locations around the actor.
     *
     * @param actor The actor that consumes the puddle.
     * @param map   The game map where the actor resides.
     * @return A string describing whether a Scarab has been spawned or if there was no space available.
     */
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
