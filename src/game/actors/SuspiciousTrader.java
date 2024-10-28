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

/**
 * Represents a Suspicious Trader character in the game, an NPC that cannot be attacked and allows trading
 * of special items for powerful rewards.
 * <p>
 * The Suspicious Trader offers trades based on items that the player possesses, allowing them to trade special
 * items like Remembrances for unique rewards.
 * </p>
 *
 * <p>Current trades include:
 * <ul>
 *     <li>"Remembrance of the Dancing Lion" - grants Divine Beast Head</li>
 *     <li>"Remembrance of the Furnace Golem" - grants Furnace Engine</li>
 * </ul>
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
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
     * Defines the behavior of the Suspicious Trader each turn. The trader does nothing.
     *
     * @param actions      The actions available to the trader (not used).
     * @param lastAction   The last action performed by the trader (not used).
     * @param map          The map where the trader is located.
     * @param display      The display object used for the game (not used).
     * @return A new {@link DoNothingAction}, as the trader does not perform actions on its turn.
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return new DoNothingAction();
    }
}

