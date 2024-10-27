package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.weapons.divinepowers.DivinePower;
import game.weapons.divinepowers.DivinePowerManager;

public class DivinePowerWeaponEffect implements AttackEffect {
    private final DivinePowerManager divinePowerManager;

    public DivinePowerWeaponEffect(DivinePower divinePower) {
        this.divinePowerManager = new DivinePowerManager(divinePower);
    }

    @Override
    public void applyEffect(Actor attacker, Actor target, GameMap map) {
        divinePowerManager.activatePower(attacker, target, map);
    }

}
