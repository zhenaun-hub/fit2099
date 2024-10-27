package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface DivinePower {

    String applyPower (Actor actor, Actor target, GameMap map);
    DivinePower transition();
    String powerDescription(Actor attacker);
    String getName();




}
