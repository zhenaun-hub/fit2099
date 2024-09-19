package game.weapons;

/**
 * Class representing a Great Knife weapon.
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class GreatKnife extends WeaponItem {
    /**
     * Constructor for the Great Knife.
     *
     * The Great Knife deals 75 damage, has a hit rate of 60%, and requires a minimum of 5 strength to wield.
     */
    public GreatKnife() {
        super("Great Knife", '†', 75, "slashes", 60, 5);
    }
}
