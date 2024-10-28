package game.weapons;


import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actors.Status;
import game.weapons.divinepowers.DivineWind;

/**
 * Represents the Divine Beast Head weapon.
 * <p>
 * The Divine Beast Head is a powerful weapon obtained by trading the Remembrance of the Dancing Lion.
 * It has the unique ability to apply divine power effects on its attacks, allowing the user to wield
 * the abilities associated with the Divine Beast. This weapon can be used to attack enemies and apply
 * a sequence of divine powers based on the power manager’s current state.
 * </p>
 *
 * Created by:
 * @ author Zhen Aun Lim
 * @ version 1.0
 */
public class DivineBeastHead extends WeaponItem {
    private final DivinePowerWeaponEffect divinePowerEffect;
    private final DivineWind divineWind = new DivineWind();

    /**
     * Constructor for Divine Beast Head.
     * <p>
     * Initializes the weapon with its name, symbol, damage, and attack verb, and
     * attaches a divine power effect to it.
     * </p>
     */
    public DivineBeastHead() {
        super("Divine Beast Head", '$', 150, "bites", 30);
        this.divinePowerEffect = new DivinePowerWeaponEffect(divineWind);
        // Add the divine power effect to the weapon
        this.addAttackEffect(divinePowerEffect);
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
