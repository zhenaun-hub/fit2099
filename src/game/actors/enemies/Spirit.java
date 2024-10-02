package game.actors.enemies;

import game.actors.Status;
import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.WanderBehaviour;
import game.weapons.BareFist;

public class Spirit extends Enemy {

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
