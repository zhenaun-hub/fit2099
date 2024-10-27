package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface DivinePower {

    void applyPower (Actor actor, GameMap map);
    DivinePower transition();




}
