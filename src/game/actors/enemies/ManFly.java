package game.actors.enemies;

import game.actors.Status;
import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.FollowBehaviour;
import game.actors.behaviours.WanderBehaviour;
import game.weapons.StingAttack;

/**
 * Class representing the Man-fly enemy.
 * <p>
 * Man-flies are enemies that wander around and follow the player when in range.
 * They use a {@code StingAttack} that can poison the player.
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class ManFly extends Enemy {

    /**
     * Constructs a Man-fly enemy with predefined behaviors and capabilities.
     *
     * @param target the target that the Man-fly will interact with, typically the player
     */
    public ManFly(Targetable target) {
        super("Man-fly", '%', 50);
        this.setIntrinsicWeapon(new StingAttack());
        this.addCapability(Status.POISON_RESISTANT);

        // Define behaviors
        this.addBehaviour(1, new AttackBehaviour(target));
        this.addBehaviour(2, new FollowBehaviour(target));
        this.addBehaviour(999, new WanderBehaviour());

        // Man-flies cannot enter floor tiles
        this.addCapability(Status.CANNOT_ENTER_FLOOR);
    }


}