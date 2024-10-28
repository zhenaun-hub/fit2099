package game.items;

/**
 * Represents a specific type of Remembrance item, the "Remembrance of the Dancing Lion".
 * <p>
 * This remembrance is awarded for defeating the Divine Beast Dancing Lion and can be traded
 * with the Suspicious Trader for unique rewards. It is marked as tradeable.
 * </p>
 *
 * Created by:
 * @ author Zhen Aun Lim
 * @ version 1.0
 */
public class RemembranceOfDancingLion extends Remembrance {

    /**
     * Constructor for RemembranceOfDancingLion.
     * <p>
     * Initializes the item with its name and adds the tradeable capability.
     * </p>
     */
    public RemembranceOfDancingLion() {
        super("Remembrance of the Dancing Lion");
        this.addCapability(ItemCapability.TRADEABLE);
    }

}
