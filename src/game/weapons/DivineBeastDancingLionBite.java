package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.weapons.divinepowers.DivinePowerManager;
import game.weapons.divinepowers.DivineWind;

/**
 * Intrinsic Weapon for Divine Beast Dancing Lion, extends IntrinsicWeapon
 * Initial divine power is Divine wind
 * Bite starts
 * Created by:
 * @author Noah Rodriguez
 */
public class DivineBeastDancingLionBite extends IntrinsicWeapon {

    private static final int BITE_DAMAGE = 150;
    private static final String BITE_VERB = "bites ";
    private static final int BITE_HIT_RATE = 30;
    private static final DivineWind INITIAL_DIVINE_POWER = new DivineWind();
    private static final DivinePowerManager DIVINE_POWER_MANAGER = new DivinePowerManager(INITIAL_DIVINE_POWER);

    /**
     * Set damage, verb and hit rate
     */
    public DivineBeastDancingLionBite() {
        super(BITE_DAMAGE, BITE_VERB, BITE_HIT_RATE);
    }

    /**
     * Activate divine power through divine power manager,
     * then do a regular attack
     * @param attacker the actor who performed the attack
     * @param target   the actor who is the target of the attack
     * @param map      the map on which the attack was executed
     * @return
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        DIVINE_POWER_MANAGER.activatePower(attacker, target, map);
        return super.attack(attacker, target, map);
    }

}
