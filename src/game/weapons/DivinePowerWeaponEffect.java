package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.weapons.divinepowers.DivinePowerManager;

public class DivinePowerWeaponEffect implements AttackEffect {
    private DivinePowerManager divinePowerManager = new DivinePowerManager();

    public DivinePowerWeaponEffect() {
        this.divinePowerManager = new DivinePowerManager();
    }

    @Override
    public void applyEffect(Actor attacker, Actor target, GameMap map) {
        divinePowerManager.activatePower(attacker, target, map);
    }

    public String getCurrentPowerName() {
        return divinePowerManager.getCurrentPowerName();
    }
}
