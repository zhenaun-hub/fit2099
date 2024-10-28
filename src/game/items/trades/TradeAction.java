package game.items.trades;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.SuspiciousTrader;

/**
 * Represents an action where an actor trades an item with the Suspicious Trader.
 * <p>
 * This action handles the trading process by removing the item from the actor's inventory
 * and executing the trade logic specified by a {@link Trade} implementation.
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class TradeAction extends Action {
    private SuspiciousTrader trader;
    private Item itemToTrade;
    private Trade trade;

    /**
     * Constructor for TradeAction.
     * @param trader The trader offering the trade.
     * @param itemToTrade The item being traded.
     * @param trade The trade logic to execute.
     */
    public TradeAction(SuspiciousTrader trader, Item itemToTrade, Trade trade) {
        this.trader = trader;
        this.itemToTrade = itemToTrade;
        this.trade = trade;
    }

    /**
     * Executes the trade action.
     * @param actor The actor performing the trade.
     * @param map   The game map.
     * @return A description of the trade result.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        // Remove the item from the actor's inventory
        actor.removeItemFromInventory(itemToTrade);
        // Execute the trade
        trade.execute(actor);
        return actor + " trades " + itemToTrade.toString() + " with " + trader + ".";
    }

    /**
     * Describes the action in the menu.
     * @param actor The actor performing the action.
     * @return The menu description.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " trades " + itemToTrade.toString() + " for " + trade.getRewardName();
    }
}
