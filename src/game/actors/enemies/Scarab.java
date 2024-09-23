package game.actors.enemies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.actors.behaviours.WanderBehaviour;
import game.items.SingleUseConsumable;

public class Scarab extends ConsumableEnemy {
    private final int HEAL_AMOUNT = 30;
    private final int MANA_AMOUNT = 50;
    /**
     * Constructor for an enemy with name, display character, and hit points.
     *
     * @param name        Name of the enemy.
     * @param displayChar Character used to represent the enemy on the map.
     * @param hitPoints   The enemy's starting hit points.
     */
    public Scarab() {
        super("Scarab", 'b', 25);
        this.addBehaviour(1, new WanderBehaviour());
    }

    @Override
    String applyEffect(Actor actor) {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEAL_AMOUNT);
        actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MANA_AMOUNT);
        return this + " is consumed by " + actor + ". ";
    }
}
