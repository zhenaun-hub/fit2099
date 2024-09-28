package game.weapons;

import game.weapons.weaponarts.WeaponArt;

/**
 * Class representing a Great Knife weapon.
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 * Modified by:
 * @author iama0001
 */
public class GreatKnife extends WeaponItem {
    /**
     * Constructor for the Great Knife.
     * <p>
     * The Great Knife deals 75 damage, has a hit rate of 60%, and requires a minimum of 5 strength to wield.
     */
    public GreatKnife() {
        super("Great Knife", '†', 75, "slashes", 60, 5);
    }

    /**
     * Constructor for the Great Knife with a weapon art.
     * <p>
     * The Great Knife deals 75 damage, has a hit rate of 60%, and requires a minimum of 5 strength to wield.
     * The Great Knife has a weapon art that can be used.
     *
     * @param weaponArt the weapon art that the Great Knife has
     */
    public GreatKnife(WeaponArt weaponArt) {
        super("Great Knife", '†', 75, "slashes", 60, 5, weaponArt);
    }
}
