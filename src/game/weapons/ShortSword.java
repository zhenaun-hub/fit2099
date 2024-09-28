package game.weapons;

import game.weapons.weaponarts.WeaponArt;

/**
 * Class representing a Short Sword weapon.
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 * Modified by:
 * @author iama0001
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

    /**
     * Constructor for the Short Sword with a weapon art.
     * <p>
     * The Short Sword deals 100 damage, has a hit rate of 75%, and requires a minimum of 10 strength to wield.
     * The Short Sword has a weapon art that can be used.
     *
     * @param weaponArt the weapon art that the Short Sword has
     */
    public ShortSword(WeaponArt weaponArt) {
        super("Short Sword", '!', 100, "slashes", 75, 10, weaponArt);
    }
}
