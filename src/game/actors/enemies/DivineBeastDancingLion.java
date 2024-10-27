package game.actors.enemies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.FollowBehaviour;
import game.positions.Gate;
import game.weapons.DivineBeastDancingLionBite;

public class DivineBeastDancingLion extends Enemy {

    private final Gate gate;

    public DivineBeastDancingLion(Targetable target, Gate gate) {
        super("Divine Beast Dancing Lion", 'S', 10000);
        this.setIntrinsicWeapon(new DivineBeastDancingLionBite());
        this.addBehaviour(1, new AttackBehaviour(target));
        this.addBehaviour(2, new FollowBehaviour(target));
        this.gate = gate;
    }

    @Override
    public String unconscious(Actor actor, GameMap map) {
        Location currentLocation = map.locationOf(this);
        currentLocation.setGround(gate);

        return super.unconscious(actor, map);
    }
}
