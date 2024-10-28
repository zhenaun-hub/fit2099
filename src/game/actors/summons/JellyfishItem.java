package game.actors.summons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;

import java.util.function.Supplier;

public class JellyfishItem extends SpiritItem {
    private final static String NAME = "Jellyfish Summon";
    private final static char DISPLAY_CHAR = 'q';
    private final static int MANA_COST = 30;
    private final Supplier<Actor> spawnSupplier;


    public JellyfishItem(Supplier spiritSupplier) {
        super(NAME, DISPLAY_CHAR, MANA_COST);
        this.spawnSupplier = spiritSupplier;
    }


    @Override
    public void summon(Actor actor, GameMap map) {
        Display display = new Display();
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

        } else {
            display.println("You do not have enough mana to use that ability!");
        }
    }


}
