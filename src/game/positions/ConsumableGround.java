package game.positions;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ConsumeAction;
import game.items.Consumable;

public abstract class ConsumableGround extends Ground implements Consumable {
    private String name;
    /**
     * Constructor.
     *
     */
    public ConsumableGround(String name, char displayChar) {
        super(displayChar, name);
        this.name = name;
    }
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        if (location.containsAnActor() && location.getActor().equals(actor)) {
            actions.add(new ConsumeAction(this));
        }
        return actions;
    }

    @Override
    public String consume(Actor actor) {
        return name + " is consumed by " + actor;
    }
}
