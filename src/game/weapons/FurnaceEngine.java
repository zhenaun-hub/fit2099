package game.weapons;


/**
 * Represents the Furnace Engine weapon.
 */
public class FurnaceEngine extends WeaponItem {
    /**
     * Constructor for Furnace Engine.
     */
    public FurnaceEngine() {
        super("Furnace Engine", 'E', 100, "stomps", 5);
        // Add explosion effect
        addAttackEffect(new ExplosionEffect(50, 10, true));
    }
}
