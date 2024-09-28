package game.weapons.weaponarts;

import edu.monash.fit2099.engine.actors.Actor;

public abstract class WeaponArt {

    private int manaCost;

    public WeaponArt(int manaCost) {
        this.manaCost = manaCost;
    }

    public int getManaCost() {
        return manaCost;
    }

    public abstract String applyEffect(Actor actor, Actor target);

    public abstract String effectDescription(Actor attacker, Actor target);
}
