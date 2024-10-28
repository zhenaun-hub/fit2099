package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.positions.Surface;

import java.util.Random;

/**
 * Class that represents a Divine Lightning Power
 * Created by:
 * @author Noah Rodriguez
 */
public class DivineLightning implements DivinePower{
    private final String NAME = "Divine Lightning";
    private final Random random = new Random();
    private final int BASE_DAMAGE = 50;
    private final int DAMAGE_MULTIPLIER = 2;
    private final Display display = new Display();

    /**
     * Hurt any actor in the locations around the actor,
     * if the ground is water then do double the damage
     *
     * @param actor - actor using the divine power
     * @param target - actor using the divine power on
     * @param map - map of where the actor is
     */
    @Override
    public void applyPower(Actor actor, Actor target, GameMap map) {
        Location attackerLocation = map.locationOf(actor);
        for (Exit exit : attackerLocation.getExits()) {
            Location surroundingLocation = exit.getDestination();

            if (surroundingLocation.containsAnActor()) {
                Actor surroundingActor = surroundingLocation.getActor();
                int damage = BASE_DAMAGE;
                if (isGroundWater(surroundingLocation)) {
                    damage *= DAMAGE_MULTIPLIER;
                }
                surroundingActor.hurt(damage);
                display.println(powerDescription());
                display.println(surroundingActor + "was hurt by " + getName() + " for " + damage + " damage!");
            }
        }
    }

    /**
     * 40% chance to transition to Divine Frost power,
     * 40% chance to transition to Divine Wind power,
     * 20% chance to stay on Divine Lightning power
     * @return
     */
    @Override
    public DivinePower transition() {
        double chance = random.nextDouble();
        if (chance < 0.40) {
            return new DivineFrost();
        } else if (chance < 0.80){
            return new DivineWind();
        } else {
            return this;
        }
    }

    /**
     * Return name of Divine Lightning
     * @return
     */
    @Override
    public String getName() {
        return NAME;
    }

    /**
     * Return long description of this Divine power
     * @return
     */
    @Override
    public String powerDescription() {
       return "Lightning courses through the earth and sky." +
               " Beware the future of the tempest, for none shall escape its wrath! " +
               "The storm calms, but the tempest's fury remains latent, waiting to strike."
               ;

    }

    private Boolean isGroundWater(Location location) {
        return location.getGround().hasCapability(Surface.WATER);
    }
}
