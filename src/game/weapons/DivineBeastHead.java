package game.weapons;


import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actors.Status;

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
        this.addAttackEffect(divinePowerEffect);
    }

    /**
     * Gets the name of the current divine power.
     * @return The current divine power name.
     */
    public String getCurrentDivinePowerName() {
        return divinePowerEffect.getCurrentPowerName();
    }

    /**
     * Returns the list of actions allowed with this weapon.
     *
     * If the actor has the required capability, an attack action is added to the list.
     *
     * @param otherActor the actor holding or interacting with the weapon
     * @param location the location of the weapon
     * @return the list of allowable actions for this weapon
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_PLAYER)) {
            String direction = location.toString();
            actions.add(new AttackAction(otherActor, direction, this));
        }
        return actions;
    }
}
