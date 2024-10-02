package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

import java.util.Random;

/**
 * Class representing a Stomp Attack.
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class StompAttack extends EffectIntrinsicWeapon {
    private static final int STOMP_DAMAGE = 100;


    /**
     * Constructor for StompAttack.
     *
     * The Stomp Attack deals 100 damage with a 5% hit rate and has a 10% chance of causing an explosion.
     */
    public StompAttack() {
        super(STOMP_DAMAGE, "stomps",5);
    }


}
