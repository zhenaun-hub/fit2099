package game.actors.memento;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.Snapshot;

public interface MementoData {
    void saveState(Actor actor, Snapshot snapshot);
    void restoreState(Actor actor, Snapshot snapshot);
}
