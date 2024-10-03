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

    private static final int SHOCKWAVE_DAMAGE = 50;
    private static final int EXPLOSION_CHANCE = 10; // 10% chance

    @Override
    public void applyEffect(Actor attacker, Actor target, GameMap map) {
        Random random = new Random();

        if (random.nextInt(100) < EXPLOSION_CHANCE) {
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
                actor.hurt(SHOCKWAVE_DAMAGE);
                System.out.println(actor + " takes " + SHOCKWAVE_DAMAGE + " collateral damage from explosion.");
            }

            if (loc.getGround().hasCapability(Surface.BURNABLE)) {
                loc.setGround(new BurningGround(loc.getGround(),5));
            }
        }
    }
}
