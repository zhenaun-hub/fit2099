package game.actors.enemies;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.AttackAction;
import game.actions.ConsumeAction;
import game.actors.Status;
import game.items.Consumable;

public abstract class ConsumableEnemy extends Enemy implements Consumable {
    /**
     * Constructor for an enemy with name, display character, and hit points.
     *
     * @param name        Name of the enemy.
     * @param displayChar Character used to represent the enemy on the map.
     * @param hitPoints   The enemy's starting hit points.
     */
    public ConsumableEnemy(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }
        actions.add(new ConsumeAction(this));
        map.removeActor(this);
        return actions;
    }

    abstract String applyEffect(Actor actor);

    @Override
    public String consume(Actor actor) {
        return applyEffect(actor);
    }
}
