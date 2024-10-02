package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface AttackEffect {
    void applyEffect(Actor attacker, Actor target, GameMap map);
}
