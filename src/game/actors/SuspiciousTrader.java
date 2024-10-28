package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.ItemCapability;
import game.items.trades.DancingLionTrade;
import game.items.trades.FurnaceGolemTrade;
import game.items.trades.Trade;
import game.items.trades.TradeAction;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SuspiciousTrader extends Actor {
    /**
     * Map of item names to their corresponding trade actions.
     */
    private Map<String, Trade> trades = new HashMap<>();

    /**
     * Constructor for the Suspicious Trader.
     */
    public SuspiciousTrader() {
        super("Suspicious Trader", 'ඞ', 9999); // High health to prevent accidental death
        this.addCapability(Status.FRIENDLY);
        initializeTrades();
    }

    /**
     * Initializes the available trades.
     */
    private void initializeTrades() {
        trades.put("Remembrance of the Dancing Lion", new DancingLionTrade());
        trades.put("Remembrance of the Furnace Golem", new FurnaceGolemTrade());
        // Future trades can be added here
    }

    /**
     * Retrieves the trade associated with a given item name.
     * @param itemName The name of the item.
     * @return The corresponding Trade, or null if none exists.
     */
    public Trade getTradeForItemName(String itemName) {
        return trades.get(itemName);
    }

    /**
     * Provides allowable actions when another actor is adjacent.
     * @param otherActor The actor interacting with the trader.
     * @param direction  The direction of the trader.
     * @param map        The game map.
     * @return An action list containing trading actions.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();



        // Get the player's inventory
        List<Item> inventory = otherActor.getItemInventory();

        // Iterate over the inventory to find tradable items
        for (Item item : inventory) {
            if (item.hasCapability(ItemCapability.TRADEABLE)) {
                Trade trade = getTradeForItemName(item.toString());
                if (trade != null) {
                    // Add a TradeAction for this item
                    actions.add(new TradeAction(this, item, trade));
                }
            }
        }

        return actions;
    }

    /**
     * The trader does nothing on its turn.
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return new DoNothingAction();
    }
}

