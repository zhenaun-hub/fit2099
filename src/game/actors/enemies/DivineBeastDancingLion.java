package game.actors.enemies;

import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.FollowBehaviour;
import game.weapons.DivineBeastDancingLionBite;

public class DivineBeastDancingLion extends Enemy {


    public DivineBeastDancingLion(Targetable target) {
        super("Divine Beast Dancing Lion", 'S', 10000);
        this.setIntrinsicWeapon(new DivineBeastDancingLionBite());
        this.addBehaviour(1, new AttackBehaviour(target));
        this.addBehaviour(2, new FollowBehaviour(target));
    }


}
