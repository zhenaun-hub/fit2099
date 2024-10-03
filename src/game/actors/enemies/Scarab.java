package game.actors.enemies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.behaviours.WanderBehaviour;
import game.actors.effects.MaxStatEffect;
import game.items.CrimsonTear;
import game.weapons.ExplosionEffect;
/**
 * Represents a Scarab enemy that wanders the map and can be consumed by the player or other actors.
 *
 * Consuming the Scarab provides a temporary boost to the actor's maximum health and mana.
 * The Scarab also explodes upon death and drops a Crimson Tear.
 *
 * Created by:
 * @author James Lay
 */
public class Scarab extends ConsumableEnemy {
    private final int HEAL_AMOUNT = 30;
    private final int MANA_AMOUNT = 50;
    private final int EFFECT_DURATION = 10;
    /**
     * Constructor for the Scarab enemy.
     * The Scarab has a display character of 'b' and 25 hit points.
     */
    public Scarab() {
        super("Scarab", 'b', 25);
        this.addBehaviour(1, new WanderBehaviour());
    }
    /**
     * Defines the effect that occurs when the Scarab is consumed.
     * The actor gains a temporary increase to max health and mana.
     *
     * @param actor the actor consuming the Scarab
     * @return a string describing the result of consuming the Scarab
     */
    @Override
    String applyEffect(Actor actor) {
        actor.addStatusEffect(new MaxStatEffect(HEAL_AMOUNT, MANA_AMOUNT, EFFECT_DURATION));
        return this + " is consumed by " + actor + ". " + actor + "'s max health is increased by " + HEAL_AMOUNT + " and mana is increased by " + MANA_AMOUNT;
    }
    /**
     * Defines the behavior when the Scarab is killed.
     * Upon death, the Scarab explodes, dealing collateral damage to nearby actors,
     * and drops a Crimson Tear at its location.
     *
     * @param actor the actor that killed the Scarab
     * @param map the game map where the Scarab died
     * @return a string describing the result of the Scarab's death
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        Location currentLocation = map.locationOf(this);
        // trigger explosion
        ExplosionEffect scarabExplosion = new ExplosionEffect(25, 100, false);
        scarabExplosion.triggerExplosionEffect(currentLocation);
        // drop crimson tear
        map.at(currentLocation.x(), currentLocation.y()).addItem(new CrimsonTear());
        map.removeActor(this);  // Remove player from the map
        return this + " met their demise in the hand of " + actor;
    }
}
