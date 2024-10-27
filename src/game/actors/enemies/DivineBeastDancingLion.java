package game.actors.enemies;

import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.FollowBehaviour;
import game.weapons.DivineBeastDancingLionBite;

public class DivineBeastDancingLion extends Enemy {

    private final static String NAME = "Divine Beast Dancing Lion";
    private final static char DISPLAY_CHAR = 'S';
    private final static int HIT_POINTS = 10000;

    public DivineBeastDancingLion(Targetable target) {
        super(NAME, DISPLAY_CHAR, HIT_POINTS);
        this.setIntrinsicWeapon(new DivineBeastDancingLionBite());
        this.addBehaviour(1, new AttackBehaviour(target));
        this.addBehaviour(2, new FollowBehaviour(target));
    }


}
