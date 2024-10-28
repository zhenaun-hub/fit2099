package game.actors.summons;

import edu.monash.fit2099.engine.actors.Actor;
import game.weapons.BlackKnife;

public class BlackKnifeTicheSpirit extends SpiritAshes{
    private final static String NAME = "Black Knife Tiche Spirit";
    private final static char DISPLAY_CHAR = 'X';
    private final static int HIT_POINTS = 300;

    public BlackKnifeTicheSpirit(Actor owner) {
        super(NAME, DISPLAY_CHAR, HIT_POINTS, owner);
        this.setIntrinsicWeapon(new BlackKnife());
    }


}
