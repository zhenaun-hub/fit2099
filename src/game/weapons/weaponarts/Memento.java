package game.weapons.weaponarts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.PlayerStats;
import game.actors.Snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Stack;


public class Memento extends WeaponArt{
    private final static int MANA_COST = 0;
    private final static int REQUIRED_HEALTH = 5;
    private final Stack<Snapshot> snapshots = new Stack<>();
    private final Random random = new Random();
    /**
     * Constructor.
     *
     */
    public Memento() {
        super(MANA_COST);
    }

    @Override
    public String applyEffect(Actor actor, Actor target, GameMap map) {
        // Ensure actor has enough hp to use weapon art
        if (actor.getAttribute(BaseActorAttributes.HEALTH) <= REQUIRED_HEALTH) {
            return actor + " does not have enough health to use Memento.";
        }

        // Deduct hp as cost for using memento
        actor.hurt(REQUIRED_HEALTH);

        // 50% chance to save or restore
        if (random.nextBoolean()) {
            snapshots.push(new Snapshot(actor.getAttribute(BaseActorAttributes.HEALTH), actor.getAttribute(BaseActorAttributes.MANA), actor.getAttribute(PlayerStats.STRENGTH)));
            return actor + " uses Memento to remember their current state.";
        } else if (!snapshots.isEmpty()) {
            Snapshot lastState = snapshots.pop();
            actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.UPDATE, lastState.getHealth());
            actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.UPDATE, lastState.getMana());
            actor.modifyAttribute(PlayerStats.STRENGTH, ActorAttributeOperations.UPDATE, lastState.getStrength());
            return actor + " uses Memento to restore their last remembered state.";
        }

        return actor + " uses Memento, but no state was restored";
    }

    @Override
    public String effectDescription(Actor attacker, Actor target) {
        return " uses Memento";
    }
}
