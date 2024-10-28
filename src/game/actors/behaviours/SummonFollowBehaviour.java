package game.actors.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import static game.utilities.Utility.distance;

public class SummonFollowBehaviour implements Behaviour {
    private final Actor enemyActor;

    public SummonFollowBehaviour(Actor target) {
        this.enemyActor = target;
    }

    @Override
    public Action getAction(Actor actor, GameMap map) {

        Location targetLocation = map.locationOf(enemyActor);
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
