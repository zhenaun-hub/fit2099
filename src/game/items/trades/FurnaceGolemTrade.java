package game.items.trades;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.effects.HealingEffect;
import game.weapons.FurnaceEngine;

/**
 * Represents a trade action where the player exchanges an item to obtain the Furnace Engine.
 * <p>
 * Upon executing this trade, the player receives a healing-over-time effect,
 * equivalent to the effects of Crimson Tear, and the Furnace Engine weapon is
 * added to their inventory.
 * </p>
 *
 * Created by:
 * @ author Zhen Aun Lim
 * @ version 1.0
 */
public class FurnaceGolemTrade implements Trade {

    /**
     * Executes the trade by applying rewards to the player.
     * <p>
     * The trade action grants the player a healing-over-time effect and adds
     * the Furnace Engine weapon to their inventory.
     * </p>
     *
     * @param actor The {@link Actor} receiving the trade benefits.
     */
    @Override
    public void execute(Actor actor) {
        // Apply healing-over-time effect equivalent to Crimson Tear
        actor.addStatusEffect(new HealingEffect(30, 5));

        // Add Furnace Engine to inventory
        actor.addItemToInventory(new FurnaceEngine());
    }

    /**
     * Provides the name of the reward item granted from the trade.
     *
     * @return The name of the reward item, "Furnace Engine".
     */
    @Override
    public String getRewardName() {
        return "Furnace Engine";
    }
}
