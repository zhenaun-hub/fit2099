package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.positions.Surface;

/**
 * Class that represents a Divine power
 * This class extends enemy
 * Created by:
 * @author Noah Rodriguez
 */
public abstract class DivinePower {

    protected final Display DISPLAY = new Display();

    /**
     * Function used to apply the logic of the DivinePower
     * @param actor - actor using the divine power
     * @param target - actor using the divine power on
     * @param map - map of where the actor is
     */
    public abstract void applyPower(Actor actor, Actor target, GameMap map);

    /**
     * Transition to the next divine power
     * @return
     */
    abstract DivinePower transition();

    /**
     * Return string name of divine power
     * @return
     */
    abstract String getName();

    /**
     * Return string description of the divine power
     * @return
     */
    abstract String powerDescription();

    /**
     * Method to check if ground is water
     * @param location
     * @return
     */
    protected boolean isGroundWater(Location location) {
        return location.getGround().hasCapability(Surface.WATER);
    }


}
