package game.actors.memento;

import edu.monash.fit2099.engine.actors.Actor;

import java.util.HashMap;
import java.util.Map;
/**
 * Manager class that stores and retrieves MementoData strategies for actors.
 * This class uses a map to associate each actor with its respective save and restore strategy.
 *
 * MementoManager allows actors to register their specific MementoData for state management.
 *
 * Created by:
 * @author James Lay
 */
public class MementoManager {
    private static final Map<Actor, MementoData> strategyMap = new HashMap<>();
    /**
     * Registers a MementoData strategy for the given actor.
     *
     * @param actor the actor for which the strategy is being registered
     * @param strategy the MementoData strategy to register
     */
    public static void registerMementoData(Actor actor, MementoData strategy) {
        strategyMap.put(actor, strategy);
    }
    /**
     * Retrieves the MementoData strategy for the given actor.
     *
     * @param actor the actor whose strategy is to be retrieved
     * @return the MementoData strategy, or null if no strategy is registered
     */    public static MementoData getMementoData(Actor actor) {
        return strategyMap.get(actor);
    }
}
