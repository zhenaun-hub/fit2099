package game.actors.summons;

import edu.monash.fit2099.engine.actors.Actor;
import game.weapons.StingAttack;

public class JellyfishSpirit extends SpiritAshes {
    private final static String NAME = "Jellyfish Spirit";
    private final static char DISPLAY_CHAR = 'J';
    private final static int HIT_POINTS = 500;

    public JellyfishSpirit(Actor owner) {
        super(NAME, DISPLAY_CHAR, HIT_POINTS, owner);
        setIntrinsicWeapon(new StingAttack());
    }
}
