package game.actors.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actors.Targetable;
import game.utilities.Utility;

public class SummonAttackBehaviour implements Behaviour {
    private final Actor ENEMY_ACTOR;


    public SummonAttackBehaviour(Actor target) {
        this.ENEMY_ACTOR = target;
    }

    /**
     * Get the action to attack the target if it is adjacent to the actor.
     * @param actor The actor performing the action
     * @param map The map the actor is on
     * @return an AttackAction if the target is adjacent, null otherwise
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        if (!map.contains(ENEMY_ACTOR)) {
            return null;
        }
            // Get the current and target location
            Location here = map.locationOf(actor);
            Location there = map.locationOf(ENEMY_ACTOR);

            // Check if the Tarnished is adjacent using Manhattan distance
            if (here != null && there != null) {
                if (Utility.isAdjacent(here, there)) {
                    return new AttackAction(ENEMY_ACTOR, map.locationOf(ENEMY_ACTOR).toString(), actor.getIntrinsicWeapon());

                }
            }

        return null;

    }

}
