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
/**
 * Class that represents a DivineBeastDancingLion boss
 * This class extends enemy
 * Created by:
 * @author Noah Rodriguez
 * Modified by:
 * @author Zhen Aun Lim
 */
public class DivineBeastDancingLion extends Enemy {

    private final Gate gate;
    private final static String NAME = "Divine Beast Dancing Lion";
    private final static char DISPLAY_CHAR = 'S';
    private final static int HIT_POINTS = 10000;

    /**
     * Constructor sets the Name, Display char and hit points of the boss
     * Set the intrinsic weapon to a DivineBeastDancingLionBite
     * Takes in a gate variable and sets it to this instance
     * @param target - target that the Boss will attack and follow
     * @param gate - gate that the boss will drop on death
     */
    public DivineBeastDancingLion(Targetable target,Gate gate) {
        super(NAME, DISPLAY_CHAR, HIT_POINTS);
        this.setIntrinsicWeapon(new DivineBeastDancingLionBite());
        this.addBehaviour(1, new AttackBehaviour(target));
        this.addBehaviour(2, new FollowBehaviour(target));
        this.gate = gate;
    }

    /**
     * When boss dies, set the ground of where the boss dies to
     * the gate back to North Belurat Tower
     * @param actor the perpetrator
     * @param map   where the actor fell unconscious
     * @return
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        Location currentLocation = map.locationOf(this);
        currentLocation.setGround(gate);
        currentLocation.addItem(new RemembranceOfDancingLion());


        return super.unconscious(actor, map);
    }
}
