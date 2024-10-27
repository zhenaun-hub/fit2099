package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.weapons.divinepowers.DivinePowerManager;
import game.weapons.divinepowers.DivineWind;

public class DivineBeastDancingLionBite extends EffectIntrinsicWeapon{

    private static final int BITE_DAMAGE = 150;
    private static final String BITE_VERB = " bites ";
    private static final int BITE_HIT_RATE = 30;
    private static final DivinePowerManager DIVINE_POWER_MANAGER = new DivinePowerManager();
    private static final DivineWind INITIAL_DIVINE_POWER = new DivineWind();

    public DivineBeastDancingLionBite() {
        super(BITE_DAMAGE, BITE_VERB, BITE_HIT_RATE);
        DIVINE_POWER_MANAGER.setCurrentPower(INITIAL_DIVINE_POWER);

    }


    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        DIVINE_POWER_MANAGER.getCurrentPowerName();
        DIVINE_POWER_MANAGER.activatePower(attacker, target, map);
        return super.attack(attacker, target, map);
    }

}
