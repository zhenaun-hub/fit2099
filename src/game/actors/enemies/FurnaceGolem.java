package game.actors.enemies;

import game.actors.Status;
import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.FollowBehaviour;
import game.actors.behaviours.WanderBehaviour;
import game.weapons.ExplosionEffect;
import game.weapons.StompAttack;

/**
 * Class representing the Furnace Golem
 * For now, it can only wander around the map.
 * @author Adrian Kristanto
 * Modified by:
 * @author Zhen Aun Lim
 * @version 2.0
 */
public class FurnaceGolem extends Enemy{


    /**
     * Constructor for the Furnace Golem.
     * @param target The target the Furnace Golem will attack or follow.
     */
    public FurnaceGolem(Targetable target) {
        super("Furnace Golem", 'A', 1000);
        this.addBehaviour(1, new AttackBehaviour(target));
        this.addBehaviour(2,new FollowBehaviour(target));
        this.addBehaviour(999, new WanderBehaviour());
        this.addCapability(Status.FIRE_RESISTANT);
        // Create a StompAttack
        StompAttack stompAttack = new StompAttack();

        // Attach the ExplosionEffect to the StompAttack
        stompAttack.addAttackEffect(new ExplosionEffect(50, 10, true));

        // Set the intrinsic weapon
        this.setIntrinsicWeapon(stompAttack);



    }




}
