package game.actors.enemies;

import game.actors.Status;
import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.FollowBehaviour;
import game.actors.behaviours.WanderBehaviour;
import game.weapons.StingAttack;

/**
 * Class representing the Man-fly enemy.
 */
public class ManFly extends Enemy {

    public ManFly(Targetable target) {
        super("Man-fly", '%', 50);
        this.setIntrinsicWeapon(new StingAttack());

        // Define behaviors
        this.addBehaviour(1, new AttackBehaviour(target));
        this.addBehaviour(2, new FollowBehaviour(target));
        this.addBehaviour(999, new WanderBehaviour());

        // Man-flies cannot enter floor tiles
        this.addCapability(Status.CANNOT_ENTER_FLOOR);
    }
}