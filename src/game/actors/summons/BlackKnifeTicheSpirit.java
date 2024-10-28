package game.actors.summons;

import edu.monash.fit2099.engine.actors.Actor;
import game.weapons.BlackKnife;

/**
 * A class that represents the Black Knife Tiche Spirit
 * @see SpiritAshes
 * @author iama0001
 */
public class BlackKnifeTicheSpirit extends SpiritAshes{
    private final static String NAME = "Black Knife Tiche Spirit";
    private final static char DISPLAY_CHAR = 'X';
    private final static int HIT_POINTS = 300;

    /**
     * Constructor.
     * @param owner the owner of the spirit
     */
    public BlackKnifeTicheSpirit(Actor owner) {
        super(NAME, DISPLAY_CHAR, HIT_POINTS, owner);
        this.setIntrinsicWeapon(new BlackKnife());
    }
}
