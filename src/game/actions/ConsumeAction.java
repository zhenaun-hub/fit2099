package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.Consumable;


/**
 * Class representing an action to consume an item
 * Note that the actor must have the consumable in their inventory
 * Otherwise, the execute method will throw an error.
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class ConsumeAction extends Action {
    /**
     * The consumable to be consumed
     */
    private final Consumable consumable;

    /**
     * Constructor.
     *
     * @param consumable the consumable to be consumed
     */
    public ConsumeAction(Consumable consumable) {
        this.consumable = consumable;
    }

    /**
     * Execute the action of consuming the consumable item
     * @param actor The actor performing the action
     * @param map The map the actor is on
     * @return a string describing the result of the action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return consumable.consume(actor, map);
    }

    /**
     * Returns a string describing the action
     * @param actor The actor performing the action
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " consumes " + consumable;
    }
}
