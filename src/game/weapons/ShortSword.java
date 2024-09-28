package game.weapons;

/**
 * Class representing a Short Sword weapon.
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class ShortSword extends WeaponItem {
    /**
     * Constructor for the Short Sword.
     * <p>
     * The Short Sword deals 100 damage, has a hit rate of 75%, and requires a minimum of 10 strength to wield.
     */
    public ShortSword() {
        super("Short Sword", '!', 100, "slashes", 75,10);
    }
}
