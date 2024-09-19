package game.actors.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Targetable;

import static game.utilities.Utility.distance;

/**
 * Class representing a follow behaviour.
 * Created by:
 *
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class FollowBehaviour implements Behaviour {
    /**
     * The target to follow
     */
    private final Targetable target;

    /**
     * Constructor.
     *
     * @param subject the Followable Actor to follow
     */
    public FollowBehaviour(Targetable subject) {
        this.target = subject;
    }

    /**
     * Get the action to follow the target if it is within 1 square of the actor.
     *
     * @param actor The actor performing the action
     * @param map   The map the actor is on
     * @return a MoveActorAction if the target is within 1 squares, null otherwise
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        Location targetLocation = target.getLocation(map);
        if (targetLocation == null || !map.contains(actor)) {
            return null;
        }

        Location here = map.locationOf(actor);


        // Check if the target is adjacent using Euclidean distance
        int currentDistance = distance(here, targetLocation);
        if (currentDistance > 1 && currentDistance <= 2) {
            for (Exit exit : here.getExits()) {
                Location destination = exit.getDestination();
                if (destination.canActorEnter(actor)) {
                    int newDistance = distance(destination, targetLocation);
                    if (newDistance < currentDistance) {
                        return new MoveActorAction(destination, exit.getName());
                    }
                }
            }
        }


        return null;
    }


}
