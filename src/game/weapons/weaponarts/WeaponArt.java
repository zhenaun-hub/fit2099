package game.weapons.weaponarts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public abstract class WeaponArt {

    private final int manaCost;

    public WeaponArt(int manaCost) {
        this.manaCost = manaCost;
    }

    public int getManaCost() {
        return manaCost;
    }

    public abstract String applyEffect(Actor actor, Actor target, GameMap map);

    public abstract String effectDescription(Actor attacker, Actor target);
}
