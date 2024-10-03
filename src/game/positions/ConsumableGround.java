package game.positions;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ConsumeAction;
import game.items.Consumable;
/**
 * Represents a type of ground that can be consumed by an actor.
 * When the actor stands on the ground, a consume action is available to the actor.
 *
 * Created by:
 * @author James Lay
 */
public abstract class ConsumableGround extends Ground implements Consumable {
    private final String NAME;
    /**
     * Constructs a consumable ground with a specified name and display character.
     *
     * @param name        the name of the ground
     * @param displayChar the character used to represent the ground on the map
     */
    public ConsumableGround(String name, char displayChar) {
        super(displayChar, name);
        this.NAME = name;
    }
    /**
     * Returns the list of allowable actions for the actor when standing on this ground.
     * If the actor is standing on this ground, a consume action is added to the available actions.
     *
     * @param actor     the actor on the ground
     * @param location  the location of the ground
     * @param direction the direction of the actor
     * @return the list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        if (location.containsAnActor() && location.getActor().equals(actor)) {
            actions.add(new ConsumeAction(this));
        }
        return actions;
    }
    /**
     * Consumes the ground, applying its effect to the actor.
     *
     * @param actor the actor consuming the ground
     * @return a string indicating the result of the consumption
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        return NAME + " is consumed by " + actor;
    }
}
