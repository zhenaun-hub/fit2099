package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface representing an item or entity that can be consumed by an Actor.
 * <p>
 * Classes implementing this interface should define the behavior when the item is consumed by an Actor.
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public interface Consumable {
    /**
     * Defines the behavior when the consumable item is used by an actor.
     *
     * @param actor The actor consuming the item.
     * @return A string describing the outcome of consuming the item.
     */
    String consume(Actor actor, GameMap map);
}
