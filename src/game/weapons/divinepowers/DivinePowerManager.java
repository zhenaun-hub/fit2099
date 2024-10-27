package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;

/**
 * Manager to manage Divine powers
 * Created by:
 * @author Noah Rodriguez
 */
public class DivinePowerManager {

    private DivinePower currentPower;
    private final Display display = new Display();
    private Random random = new Random();

    /**
     * Set the current power to what is passed in the parameter
     * @param currentPower
     */
    public DivinePowerManager(DivinePower currentPower) {
        this.currentPower = currentPower;
    }


    /**
     * Use the current power, then there is a 1/4 chance to
     * transition to the next current power.
     *
     * @param attacker - actor using the divine power
     * @param target - actor that is being attacked
     * @param map - map of the actor using the divine power
     */
    public void activatePower(Actor attacker, Actor target, GameMap map){
        currentPower.applyPower(attacker, target, map);
        double chance = random.nextDouble();
        if (chance < 0.25) {
            currentPower = currentPower.transition();
            display.println("Divine power changes to " + currentPower.getName());
        } else {
            display.println("Divine power is still " + currentPower.getName());
        }
    }

    /**
     * For future extensions, be able to change the current divine power
     * @param currentPower
     */
    public void setCurrentPower(DivinePower currentPower) {
        this.currentPower = currentPower;
    }

}
