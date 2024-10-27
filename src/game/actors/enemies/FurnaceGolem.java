package game.actors.enemies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;
import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.FollowBehaviour;
import game.actors.behaviours.WanderBehaviour;
import game.items.RemembranceOfFurnaceGolem;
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
        this.addCapability(Status.FIRE_RESISTANT);
        // Create a StompAttack
        StompAttack stompAttack = new StompAttack();

        // Attach the ExplosionEffect to the StompAttack
        stompAttack.addAttackEffect(new ExplosionEffect(50, 10, true));

        // Set the intrinsic weapon
        this.setIntrinsicWeapon(stompAttack);



    }

    /**
     * Drops the remembrance upon death.
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        Location location = map.locationOf(this);
        location.addItem(new RemembranceOfFurnaceGolem());
        map.removeActor(this);
        return this + " has been defeated by " + actor + "!";
    }




}
