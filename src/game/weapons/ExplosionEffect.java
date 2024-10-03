package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.positions.BurningGround;
import game.positions.Surface;

import java.util.List;
import java.util.Random;


/**
 * Class representing the explosion effect caused by certain attacks, such as the Furnace Golem's stomp.
 *
 * The explosion deals collateral damage to actors in the surrounding area and burns the ground if it is burnable.
 *
 * Created by:
 * @author Zhen Aun Lim
 * Modified by:
 * @author James Lay
 * @version 1.0
 */

public class ExplosionEffect implements AttackEffect{
    private int shockwaveDamage;
    private int explosionChance;
    private boolean burnGround;

    /**
     * Constructor for the ExplosionEffect, allowing dynamic shockwave damage and explosion chance.
     *
     * @param shockwaveDamage the amount of collateral damage dealt to nearby actors
     * @param explosionChance the percentage chance (0-100) that an explosion occurs
     * @param burnGround whether the explosion will set the ground on fire
     */
    public ExplosionEffect(int shockwaveDamage, int explosionChance, boolean burnGround) {
        this.shockwaveDamage = shockwaveDamage;
        this.explosionChance = explosionChance;
        this.burnGround = burnGround;
    }

    @Override
    public void applyEffect(Actor attacker, Actor target, GameMap map) {
        Random random = new Random();

        if (random.nextInt(100) <= explosionChance) {
            String result = attacker + "'s attack results in a shockwave in the surrounding areas!";
            System.out.println(result);

            // Trigger explosion effect at attacker's location
            triggerExplosionEffect(map.locationOf(attacker));
        }
    }

    /**
     * Triggers an explosion effect at a central location.
     *
     * The explosion causes collateral damage to all actors in the surrounding area
     * and burns the ground if it is registered as burnable with the {@link }.
     *
     * @param center the center of the explosion, surrounding locations will be affected
     */

    public void triggerExplosionEffect(Location center) {
        List<Location> surroundingLocations = center.getExits().stream()
                .map(Exit::getDestination)
                .toList();

        for (Location loc : surroundingLocations) {
            if (loc.containsAnActor()) {
                Actor actor = loc.getActor();
                actor.hurt(shockwaveDamage);
                System.out.println(actor + " takes " + shockwaveDamage + " collateral damage from explosion.");
            }

            if (burnGround && loc.getGround().hasCapability(Surface.BURNABLE)) {
                loc.setGround(new BurningGround(loc.getGround(),5));
            }
        }
    }
}
