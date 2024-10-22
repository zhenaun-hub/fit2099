package game.actors.memento;

import edu.monash.fit2099.engine.actors.Actor;

import java.util.HashMap;
import java.util.Map;

public class MementoManager {
    private static final Map<Actor, MementoData> strategyMap = new HashMap<>();

    // Method to register a save strategy for an actor
    public static void registerMementoData(Actor actor, MementoData strategy) {
        strategyMap.put(actor, strategy);
    }

    // Method to get the save strategy for an actor
    public static MementoData getMementoData(Actor actor) {
        return strategyMap.get(actor);
    }
}
