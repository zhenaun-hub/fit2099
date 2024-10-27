package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Class that represents an interface for Divine powers
 * Created by:
 * @author Noah Rodriguez
 */
public interface DivinePower {

    /**
     * Function used to apply the logic of the DivinePower
     * @param actor - actor using the divine power
     * @param target - actor using the divine power on
     * @param map - map of where the actor is
     */
    void applyPower (Actor actor, Actor target, GameMap map);

    /**
     * Transition to the next divine power
     * @return
     */
    DivinePower transition();

    /**
     * Return string name of divine power
     * @return
     */
    String getName();

    /**
     * Return string description of the divine power
     * @return
     */
    String powerDescription();



}
