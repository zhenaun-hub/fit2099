package game.actors.enemies;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.AttackAction;
import game.actions.ConsumeAction;
import game.actors.Status;
import game.items.Consumable;
/**
 * Represents an abstract class for an enemy that can be consumed by the player or another actor.
 * Provides common framework for enemies that can be attacked and consumed, triggering specific effects upon consumption.
 *
 * Created by:
 * @author James Lay
 */
public abstract class ConsumableEnemy extends Enemy implements Consumable {
    /**
     * Constructor for a consumable enemy.
     *
     * @param name        the name of the enemy
     * @param displayChar the character used to represent the enemy on the map
     * @param hitPoints   the initial hit points of the enemy
     */
    public ConsumableEnemy(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }
    /**
     * Defines the allowable actions that another actor can perform on this enemy.
     * If the actor is hostile to enemies, it can attack or consume the enemy.
     *
     * @param otherActor the actor interacting with the enemy
     * @param direction  the direction of the interaction
     * @param map        the game map
     * @return an action list containing the available actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }
        actions.add(new ConsumeAction(this));
        return actions;
    }
    /**
     * Abstract method to define the specific effect that occurs when the enemy is consumed.
     *
     * @param actor the actor consuming the enemy
     * @return a string describing the effect
     */
    abstract String applyEffect(Actor actor);
    /**
     * Consumes the enemy, triggering its defined effect.
     *
     * @param actor the actor consuming the enemy
     * @return a string describing the result of the consumption
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        map.removeActor(this);
        return applyEffect(actor);
    }
}
