package game.items.trades;

import edu.monash.fit2099.engine.actors.Actor;
/**
 * Interface representing a trade action in the game.
 * <p>
 * Implementing classes define the specific logic of a trade, allowing an item to be exchanged
 * for a reward. Each trade specifies the reward and its associated action.
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public interface Trade {
    /**
     * Executes the trade, applying its effects to the specified actor.
     *
     * @param actor The actor performing the trade.
     */
    void execute(Actor actor);

    /**
     * Retrieves the name of the reward obtained from the trade.
     *
     * @return The name of the reward as a string.
     */
    String getRewardName();
}
