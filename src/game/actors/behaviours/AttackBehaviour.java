package game.actors.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actors.Targetable;
import game.utilities.Utility;

/**
 * Class representing an attack behaviour.
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class AttackBehaviour implements Behaviour {
    /**
     * The target to attack
     */
    private final Targetable target;

    /**
     * Constructor.
     *
     * @param target the target to attack
     */
    public AttackBehaviour(Targetable target) {
        this.target = target;
    }

    /**
     * Get the action to attack the target if it is adjacent to the actor.
     * @param actor The actor performing the action
     * @param map The map the actor is on
     * @return an AttackAction if the target is adjacent, null otherwise
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        if (!map.contains(target.getActor())) {
            return null;
        }

        // Get the current and target location
        Location here = map.locationOf(actor);
        Location there = map.locationOf(target.getActor());

        // Check if the Tarnished is adjacent using Manhattan distance
        if (Utility.isAdjacent(here, there)) {
            return new AttackAction(target.getActor(), map.locationOf(target.getActor()).toString(), actor.getIntrinsicWeapon());
        }

        return null;
    }


}
