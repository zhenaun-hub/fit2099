package game.items;


import edu.monash.fit2099.engine.items.Item;
/**
 * Abstract base class representing a Remembrance item dropped by powerful enemies.
 * <p>
 * Remembrances can be traded for unique rewards and possess the common identifier of a '*' display character.
 * Subclasses should define the specific type of remembrance and any associated functionalities.
 * </p>
 *
 * Created by:
 * @ author Zhen Aun Lim
 * @ version 1.0
 */
public abstract class Remembrance extends Item  {
    /**
     * Constructor for Remembrance.
     * <p>
     * Initializes the remembrance item with the specified name and sets the display character to '*'.
     * </p>
     *
     * @param name The name of the remembrance item.
     */
    public Remembrance(String name) {
        super(name, '*', true);
    }

}
