package game.actors.enemies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.behaviours.WanderBehaviour;
import game.items.CrimsonTear;
import game.weapons.ExplosionEffect;

public class Scarab extends ConsumableEnemy {
    private final int HEAL_AMOUNT = 30;
    private final int MANA_AMOUNT = 50;
    /**
     * Constructor for an enemy with name, display character, and hit points.
     */
    public Scarab() {
        super("Scarab", 'b', 25);
        this.addBehaviour(1, new WanderBehaviour());
    }

    @Override
    String applyEffect(Actor actor) {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEAL_AMOUNT);
        actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MANA_AMOUNT);
        return this + " is consumed by " + actor + ". " + actor + "'s max health is increased by " + HEAL_AMOUNT + " and mana is increased by " + MANA_AMOUNT;
    }

    @Override
    public String unconscious(Actor actor, GameMap map) {
        Location currentLocation = map.locationOf(this);
        // trigger explosion
        ExplosionEffect explosionEffect = new ExplosionEffect();
        explosionEffect.triggerExplosionEffect(currentLocation);
        // drop crimson tear
        map.at(currentLocation.x(), currentLocation.y()).addItem(new CrimsonTear());
        map.removeActor(this);  // Remove player from the map
        return this + " met their demise in the hand of " + actor;
    }
}
