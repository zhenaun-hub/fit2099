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

    public DivineBeastDancingLion(Targetable target) {
        super("Divine Beast Dancing Lion", 'S', 10000);
        this.setIntrinsicWeapon(new DivineBeastDancingLionBite());
        this.addBehaviour(1, new AttackBehaviour(target));
        this.addBehaviour(2, new FollowBehaviour(target));
    }



}
