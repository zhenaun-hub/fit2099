package game.actors.memento;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Snapshot;

import java.util.Map;

/**
 * Interface representing a memento pattern for saving and restoring actor states.
 * This allows an actor's state to be captured and restored later.
 *
 * Implementing classes must define how to save and restore state for specific actors.
 *
 * Created by:
 * @author James Lay
 */
public interface MementoData {
    /**
     * Saves the state of the specified actor into the provided snapshot.
     *
     * @param actor the actor whose state is being saved
     * @param snapshot the snapshot to store the actor's state
     */
    void saveState(Actor actor, Actor target, Snapshot snapshot, GameMap map);
    /**
     * Restores the state of the specified actor from the provided snapshot.
     *
     * @param actor the actor whose state is being restored
     * @param snapshot the snapshot containing the saved state
     */
    void restoreState(Actor actor, Actor target, Snapshot snapshot, GameMap map);
}
