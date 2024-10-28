package game.actors.enemies;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.AttackAction;
import game.actors.Status;
import game.actors.behaviours.WanderBehaviour;

import java.util.HashMap;
import java.util.Map;

/**
 * An abstract class that represents an enemy in the game.
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public abstract class Enemy extends Actor {

    /**
     * A map of behaviours with their respective priorities.
     * Lower numbers indicate higher priority.
     */
    protected Map<Integer, Behaviour> behaviours = new HashMap<>();

    /**
     * Constructor for an enemy with name, display character, and hit points.
     *
     * @param name        Name of the enemy.
     * @param displayChar Character used to represent the enemy on the map.
     * @param hitPoints   The enemy's starting hit points.
     */
    public Enemy(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.addCapability(Status.HOSTILE_TO_PLAYER);
        this.addCapability(Status.CANNOT_ENTER_FLOOR);

        if (this.getAttributeMaximum(BaseActorAttributes.HEALTH) >= 1000){
            this.addCapability(Status.PLAYER_CAN_SUMMON);
        }

        this.addBehaviour(999, new WanderBehaviour());
    }

    /**
     * Determines the action the enemy performs on its turn.
     * The enemy iterates over its behaviours in order of priority, executing the first valid behaviour.
     *
     * @param actions      A list of available actions for this turn (not used in this implementation).
     * @param lastAction   The last action the enemy performed (if applicable).
     * @param map          The game map containing the enemy.
     * @param display      The display for output (e.g., console display).
     * @return The action to be performed by the enemy.
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(this, map);
            if (action != null) {
                if (!this.isConscious()) {
                    this.unconscious(map);
                }
                return action;
            }
        }
        return new DoNothingAction();
    }

    /**
     * Determines the actions that can be performed on the enemy by another actor.
     * If the other actor is hostile to enemies, it can attack this enemy.
     *
     * @param otherActor   The actor interacting with the enemy.
     * @param direction    The direction from which the other actor approaches.
     * @param map          The game map where the interaction occurs.
     * @return A list of allowable actions for the other actor.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }
        return actions;
    }

    /**
     * Add a behaviour to the enemy with a given priority.
     *
     * @param priority  the priority of the behaviour (lower is higher priority)
     * @param behaviour the behaviour to add
     */
    public void addBehaviour(int priority, Behaviour behaviour) {
        behaviours.put(priority, behaviour);
    }
}
