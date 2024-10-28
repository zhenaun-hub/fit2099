package game.actors.summons;

import edu.monash.fit2099.engine.actors.Actor;
import game.weapons.DivineBeastDancingLionBite;

/**
 * A class that represents the Wolf Spirit.
 * @see SpiritAshes
 * @author iama0001
 */
public class WolfSpirit extends SpiritAshes {
    private final static String NAME = "Wolf Spirit";
    private final static char DISPLAY_CHAR = 'Q';
    private final static int HIT_POINTS = 80;

    /**
     * Constructor.
     * @param owner the owner of the spirit
     */
    public WolfSpirit(Actor owner) {
        super(NAME, DISPLAY_CHAR, HIT_POINTS, owner);
        this.setIntrinsicWeapon(new DivineBeastDancingLionBite());

    }

}
