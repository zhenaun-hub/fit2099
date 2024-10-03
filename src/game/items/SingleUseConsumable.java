package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ConsumeAction;

/**
 * Abstract class representing a single-use consumable item in the game.
 * Once consumed, the item is removed from the actor's inventory.
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public abstract class SingleUseConsumable extends Item implements Consumable {
    private String name;

    /**
     * Constructor to create a single-use consumable item.
     *
     * @param name the name of the consumable item.
     * @param displayChar the character used to represent this item in the UI.
     */
    public SingleUseConsumable(String name, char displayChar) {
        super(name, displayChar, true);
        this.name = name;
    }

    /**
     * Defines the allowable actions for the consumable item.
     * The item can be consumed by the owner, which will remove it from their inventory.
     *
     * @param owner the actor owning the consumable item.
     * @return an ActionList containing the {@link ConsumeAction} for this item.
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return actions;
    }

    /**
     * Consumes the item and removes it from the actor's inventory.
     *
     * @param actor the actor consuming the item.
     * @return a string indicating the item has been consumed by the actor.
     */
    @Override
    public String consume(Actor actor, GameMap map) {

        actor.removeItemFromInventory(this);

        return name + " is consumed by " + actor;
    }

}
