package game.items.trades;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.effects.HealingEffect;
import game.weapons.FurnaceEngine;

public class FurnaceGolemTrade implements Trade {
    @Override
    public void execute(Actor actor) {
        // Apply healing over time effect equivalent to Crimson Tear
        actor.addStatusEffect(new HealingEffect(30, 5));

        // Add Furnace Engine to inventory
        actor.addItemToInventory(new FurnaceEngine());
    }

    @Override
    public String getRewardName() {
        return "Furnace Engine";
    }
}
