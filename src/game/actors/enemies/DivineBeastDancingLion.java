package game.actors.enemies;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.AttackAction;
import game.actors.Status;
import game.actors.Targetable;
import game.actors.behaviours.AttackBehaviour;
import game.actors.behaviours.FollowBehaviour;
import game.weapons.AttackEffect;
import game.weapons.BareFist;
import game.weapons.DivineBeastDancingLionBite;
import game.weapons.EffectIntrinsicWeapon;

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



}
