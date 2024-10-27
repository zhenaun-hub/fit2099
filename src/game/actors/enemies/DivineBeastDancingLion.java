package game.actors.enemies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.FollowBehaviour;
import game.items.RemembranceOfDancingLion;
import game.weapons.DivineBeastDancingLionBite;

public class DivineBeastDancingLion extends Enemy {

    private final static String NAME = "Divine Beast Dancing Lion";
    private final static char DISPLAY_CHAR = 'S';
    private final static int HIT_POINTS = 10000;

    public DivineBeastDancingLion(Targetable target) {
        super(NAME, DISPLAY_CHAR, HIT_POINTS);
        this.setIntrinsicWeapon(new DivineBeastDancingLionBite());
        this.addBehaviour(1, new AttackBehaviour(target));
        this.addBehaviour(2, new FollowBehaviour(target));
    }

    /**
     * Drops the remembrance upon death.
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        Location location = map.locationOf(this);
        location.addItem(new RemembranceOfDancingLion());
        map.removeActor(this);
        return this + " has been defeated by " + actor + "!";
    }


}
