package game.items.trades;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.weapons.DivineBeastHead;

/**
 * Represents a trade action where the player exchanges an item to obtain the Divine Beast Head.
 * <p>
 * Upon executing this trade, the player's maximum health and mana are increased,
 * and the Divine Beast Head weapon is added to their inventory.
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class DancingLionTrade implements Trade {
    /**
     * Executes the trade by applying rewards to the player.
     * <p>
     * The trade action increases the player's maximum health and mana and adds
     * the Divine Beast Head weapon to their inventory.
     * </p>
     *
     * @param actor The {@link Actor} receiving the trade benefits.
     */
    @Override
    public void execute(Actor actor) {
        //increase max health and mana
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 50);
        actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, 100);

        // Add Divine Beast Head to inventory
        actor.addItemToInventory(new DivineBeastHead());
    }

    /**
     * Provides the name of the reward item granted from the trade.
     *
     * @return The name of the reward item, "Divine Beast Head".
     */
    @Override
    public String getRewardName() {
        return "Divine Beast Head";
    }
}
