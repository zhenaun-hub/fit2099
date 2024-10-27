package game.actors.enemies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.FollowBehaviour;
import game.positions.Gate;
import game.items.RemembranceOfDancingLion;
import game.weapons.DivineBeastDancingLionBite;

public class DivineBeastDancingLion extends Enemy {

    private final Gate gate;
    private final static String NAME = "Divine Beast Dancing Lion";
    private final static char DISPLAY_CHAR = 'S';
    private final static int HIT_POINTS = 10000;

    public DivineBeastDancingLion(Targetable target,Gate gate) {
        super(NAME, DISPLAY_CHAR, HIT_POINTS);
        this.setIntrinsicWeapon(new DivineBeastDancingLionBite());
        this.addBehaviour(1, new AttackBehaviour(target));
        this.addBehaviour(2, new FollowBehaviour(target));
        this.gate = gate;
    }

    @Override
    public String unconscious(Actor actor, GameMap map) {
        Location currentLocation = map.locationOf(this);
        currentLocation.setGround(gate);
        currentLocation.addItem(new RemembranceOfDancingLion());


        return super.unconscious(actor, map);
    }
}
