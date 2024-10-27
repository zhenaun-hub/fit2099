package game.weapons;



/**
 * Represents the Divine Beast Head weapon.
 */
public class DivineBeastHead extends WeaponItem {
    private DivinePowerWeaponEffect divinePowerEffect;

    /**
     * Constructor for Divine Beast Head.
     */
    public DivineBeastHead() {
        super("Divine Beast Head", '$', 150, "bites", 30);
        this.divinePowerEffect = new DivinePowerWeaponEffect();
        // Add the divine power effect to the weapon
        addAttackEffect(divinePowerEffect);
    }

    /**
     * Gets the name of the current divine power.
     * @return The current divine power name.
     */
    public String getCurrentDivinePowerName() {
        return divinePowerEffect.getCurrentPowerName();
    }
}
