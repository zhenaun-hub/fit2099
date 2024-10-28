package game.actors.summons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An interface for items that can summon actors.
 * @author iama0001
 */
public interface Summonable {

    void summon(Actor actor, GameMap map);

    String getName();

    int getManaCost();

}
