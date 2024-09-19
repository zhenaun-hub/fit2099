package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Interface representing an entity that can be targeted, followed, or attacked in the game.
 * <p>
 * Classes implementing this interface should provide methods for retrieving their
 * location on the game map, and indicate whether they can be attacked or followed.
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public interface Targetable {
    /**
     * Retrieves the location of the targetable entity on the game map.
     *
     * @param map The current game map.
     * @return The location of the entity on the game map.
     */
    Location getLocation(GameMap map);

    /**
     * Indicates whether the targetable entity can be attacked.
     *
     * @return true if the entity can be attacked, false otherwise.
     */
    boolean isAttackable();

    /**
     * Indicates whether the targetable entity can be followed by enemies.
     *
     * @return true if the entity can be followed, false otherwise.
     */
    boolean isFollowable();

    /**
     * Retrieves the targetable entity as an Actor.
     *
     * @return The entity as an Actor object.
     */
    Actor getActor();
}
