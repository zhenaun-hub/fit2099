package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Ground;
import game.actors.PlayerStats;
import game.actors.enemies.ConsumableEnemy;

/**
 * A class that represents a random puddle of water.
 * Created by:
 * @author Adrian Kristanto
 * Modified by: James Lay
 *
 */
public class Puddle extends ConsumableGround {
    private final int MANA_AMOUNT = 5;
    public Puddle() {
        super("Puddle", '~');
    }
    @Override
    public String consume(Actor actor) {
        actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MANA_AMOUNT);
        return this + " consumed by " + actor + ". Mana is increased by " + MANA_AMOUNT;
    }
}
