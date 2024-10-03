package game.actors.enemies;

import game.actors.Status;
import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.WanderBehaviour;
import game.weapons.BareFist;


/**
 * Class representing the Spirit enemy.
 * <p>
 * Spirits are enemies that wander aimlessly and attack the player when adjacent.
 * They use a bare fist attack.
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class Spirit extends Enemy {

    /**
     * Constructs a Spirit enemy with predefined behaviors and capabilities.
     *
     * @param target the target that the Spirit will interact with, typically the player
     */
    public Spirit(Targetable target) {
        super("Spirit", '&', 100);
        this.setIntrinsicWeapon(new BareFist());

        // Define behaviors
        this.addBehaviour(1, new AttackBehaviour(target));
        this.addBehaviour(999, new WanderBehaviour());

        // Spirits cannot enter floor tiles
        this.addCapability(Status.CANNOT_ENTER_FLOOR);
    }
}
