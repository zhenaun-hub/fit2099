package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.Random;

/**
 * Class that represents a Divine Wind Power
 * Created by:
 * @author Noah Rodriguez
 */
public class DivineWind implements DivinePower {
    private Random random = new Random();
    private final String NAME = "Divine Wind";
    private final Display display = new Display();

    /**
     * Move target to a random location around the actor
     * using this divine power.
     *
     * @param actor - actor using the divine power
     * @param target - actor using the divine power on
     * @param map - map of where the actor is
     */
    @Override
    public void applyPower(Actor actor, Actor target, GameMap map) {
        Random random = new Random();
        ArrayList<Exit> possibleExits = new ArrayList<>();

        for (Exit exit : map.locationOf(actor).getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor)) {
                possibleExits.add(exit);
            }
        }

        if (!possibleExits.isEmpty()) {
            Exit selectedExit = possibleExits.get(random.nextInt(possibleExits.size()));
            Location destination = selectedExit.getDestination();
            String direction = destination.toString();
            map.moveActor(target, destination);
            display.println(powerDescription());
            display.println(actor + " has been flown to " + direction );
        }
    }

    /**
     * 30% chance to transition to Divine Frost power
     * 70% chance to transition to Divine Lightning power
     * @return
     */
    @Override
    public DivinePower transition() {
        double chance = random.nextDouble();
        if (chance < 0.30) {
            return new DivineFrost();
        } else {
            return new DivineLightning();
        }
    }

    /**
     * Return name of Divine Wind
     * @return
     */
    @Override
    public String getName() {
        return NAME;
    }

    /**
     * Long Description of Divine Wind power
     * @return
     */
    @Override
    public String powerDescription() {
        return "The wind howl and rage, lifting you like a leaf in the storm.";

    }

}
