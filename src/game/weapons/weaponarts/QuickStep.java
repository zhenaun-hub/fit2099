package game.weapons.weaponarts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import java.util.ArrayList;
import java.util.Random;

/**
 * A weapon art that allows the actor to move to a random adjacent location.
 * Created by:
 * @author iama0001
 */
public class QuickStep extends WeaponArt{

    /**
     * Constructor.
     */
    public QuickStep() {
        super(0);
    }

    /**
     * Apply the effect of the weapon art.
     * Gets all adjacent possible exits, and moves the actor to a random empty adjacent location if possible.
     *
     * @param actor the actor using the weapon art
     * @param target the target actor that is being attacked
     * @param map the map where the weapon art is used
     * @return a string describing the effect of the weapon art
     */
    @Override
    public String applyEffect(Actor actor, Actor target, GameMap map){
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

            map.moveActor(actor, destination);

            return effectDescription(actor, target) + direction;
        }
        else {
            return null;
        }
    }

    /**
     * Return a string describing the effect of the weapon art.
     *
     * @param attacker the actor using the weapon art
     * @param target the target actor that is being attacked
     * @return a string describing the effect of the weapon art
     */
    @Override
    public String effectDescription(Actor attacker, Actor target){
        return attacker + " escapes to ";
    }
}
