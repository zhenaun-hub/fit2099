package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

public abstract class Remembrance extends Item {
    public Remembrance(String name) {
        super(name, '*', true);
    }

    public abstract void applyTradeEffects(Actor actor);
}
