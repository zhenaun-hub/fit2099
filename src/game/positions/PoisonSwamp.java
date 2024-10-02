package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.PoisonEffect;
import game.actors.Status;

public class PoisonSwamp extends Ground {

    private static final int POISON_DAMAGE = 5;
    private static final int POISON_DURATION = 3;

    /**
     * Constructor.
     *
     *
     */
    public PoisonSwamp() {
        super('+', "Poison Swamp");

    }

    @Override
    public void tick(Location location) {
        super.tick(location);
        if (location.containsAnActor()) {
            Actor actor = location.getActor();
            if (!actor.hasCapability(Status.POISON_RESISTANT)) {
                PoisonEffect poisonEffect = new PoisonEffect(POISON_DAMAGE,POISON_DURATION,"Poison Swamp");
                actor.addStatusEffect(poisonEffect);
            }


        }
    }
}
