package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.positions.Surface;

import java.util.Random;

public class DivineLightning implements DivinePower{
    private final String NAME = "Divine Lightning";
    private final Random random = new Random();
    private final int BASE_DAMAGE = 50;
    private final int DAMAGE_MULTIPLIER = 2;

    @Override
    public String applyPower(Actor actor, Actor target, GameMap map) {
        System.out.println("Using Divine Lightning");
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
                System.out.println(surroundingActor + "was hurt by " + getName() + " for " + damage + " damage!");
                return surroundingActor + "was hurt by " + getName() + " for " + damage + " damage!";
            }
        }
        return "";
    }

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

    @Override
    public String powerDescription(Actor attacker) {
        return "";
    }

    @Override
    public String getName() {
        return NAME;
    }

    private Boolean isGroundWater(Location location) {
        return location.getGround().hasCapability(Surface.WATER);
    }
}
