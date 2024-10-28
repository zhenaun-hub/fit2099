package game.actors.summons.summonitems;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;

import java.util.function.Supplier;


/**
 * A class that represents the Black Knife Tiche Summon Item
 * @author iama0001
 */
public class BlackKnifeTicheItem extends SpiritItem {
    private final static String NAME = "Black Knife Tiche Summon";
    private final static char DISPLAY_CHAR = 'z';
    private final static int MANA_COST = 100;
    private final Supplier<Actor> spawnSupplier;

    /**
     * Constructor.
     * @param spiritSupplier a supplier that supplies the Black Knife Tiche Spirit
     */
    public BlackKnifeTicheItem(Supplier spiritSupplier) {
        super(NAME, DISPLAY_CHAR, MANA_COST);
        this.spawnSupplier = spiritSupplier;
    }

    /**
     * Summons the Black Knife Tiche Spirit
     * @param actor the actor that is summoning the spirit
     * @param map the map where the spirit is being summoned
     */
    @Override
    public void summon(Actor actor, GameMap map) {
        if (actor.getAttribute(BaseActorAttributes.MANA) >= getManaCost()) {

            actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.DECREASE, getManaCost());

            for (Exit exit : map.locationOf(actor).getExits()) {
                Location destination = exit.getDestination();
                if (destination.canActorEnter(actor)) {
                    Actor spiritSummon = spawnSupplier.get();
                    map.addActor(spiritSummon, destination);
                    actor.addCapability(Status.SUMMON_ACTIVE);
                    break;
                }
            }
        }
    }
}
