package game.weapons.weaponarts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Snapshot;
import game.actors.memento.MementoData;
import game.actors.memento.MementoManager;

import java.util.Random;
import java.util.Stack;

/**
 * Memento is a weapon art that allows an actor to save and restore their state.
 * The weapon art has a 50% chance of saving or restoring an actor's health, mana, and strength.
 *
 * Using Memento costs a small amount of health and can only be used when the actor has enough health.
 *
 * Created by:
 * @author James Lay
 */
public class Memento extends WeaponArt{
    private final static int MANA_COST = 0;
    private final static int REQUIRED_HEALTH = 5;
    private final Stack<Snapshot> snapshots = new Stack<>();
    private final Random random = new Random();

    /**
     * Constructor that sets the mana cost for using Memento.
     */
    public Memento() {
        super(MANA_COST);
    }

    /**
     * Applies the effect of the Memento weapon art, which either saves the actor's current state
     * or restores the most recent saved state.
     *
     * @param actor the actor using the weapon art
     * @param target the target actor (not used in this weapon art)
     * @param map the game map (not used in this weapon art)
     * @return a message indicating the result of using Memento
     */
    @Override
    public String applyEffect(Actor actor, Actor target, GameMap map) {
        // Ensure actor has enough hp to use weapon art
        if (actor.getAttribute(BaseActorAttributes.HEALTH) <= REQUIRED_HEALTH) {
            return actor + " does not have enough health to use Memento.";
        }

        MementoData mementoData = MementoManager.getMementoData(actor);

        if (mementoData == null) {
            return actor + " cannot use Memento.";
        }

        // 50% chance to save or restore
        if (random.nextBoolean()) {
            Snapshot snapshot = new Snapshot();
            mementoData.saveState(actor, target, snapshot, map);
            snapshots.push(snapshot);
            // Deduct hp as cost for using memento
            actor.hurt(REQUIRED_HEALTH);
            return actor + " uses Memento to remember their current state.";
        } else if (!snapshots.isEmpty()) {
            Snapshot lastState = snapshots.pop();
            mementoData.restoreState(actor, target, lastState, map);
            // Deduct hp as cost for using memento
            actor.hurt(REQUIRED_HEALTH);
            return actor + " uses Memento to restore their last remembered state.";
        }

        return actor + " uses Memento, but no state was restored";
    }

    /**
     * Describes the effect of the Memento weapon art.
     *
     * @param attacker the actor using the weapon art
     * @param target the target actor (not used in this weapon art)
     * @return a description of the Memento effect
     */
    @Override
    public String effectDescription(Actor attacker, Actor target) {
        return " uses Memento";
    }
}
