package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;

public class DivinePowerManager {

    private DivinePower currentPower;
    private final Display display = new Display();
    private Random random = new Random();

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

    public String getCurrentPowerName() {
        return currentPower.getName();
    }

    public void setCurrentPower(DivinePower currentPower) {
        this.currentPower = currentPower;
    }
}
