package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.weapons.divinepowers.DivinePowerManager;

public class DivineBeastDancingLionBite extends EffectIntrinsicWeapon{

    private static final int BITE_DAMAGE = 150;
    private static final String BITE_VERB = " bites ";
    private static final int BITE_HIT_RATE = 30;
    private DivinePowerManager divinePowerManager = new DivinePowerManager();

    public DivineBeastDancingLionBite() {
        super(BITE_DAMAGE, BITE_VERB, BITE_HIT_RATE);

    }


    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        divinePowerManager.getCurrentPowerName();

        divinePowerManager.activatePower(attacker, target, map);
        return super.attack(attacker, target, map);
    }

}
