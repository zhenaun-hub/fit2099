package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

public abstract class Remembrance extends Item implements Tradeable {
    public Remembrance(String name) {
        super(name, '*', true);
    }

    /**
     * Applies the trade effects specific to this remembrance when traded.
     * Implemented from Tradeable interface.
     * @param actor The actor trading the remembrance.
     */
    @Override
    public abstract void onTrade(Actor actor);
}
