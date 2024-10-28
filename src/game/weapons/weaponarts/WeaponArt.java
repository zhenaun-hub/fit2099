package game.weapons.weaponarts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Abstract class representing weapon arts that can be used by weapon items.
 * This class defines the general behaviors of weapon arts, such as applying the effect of the weapon art
 * and providing a description of the effect.
 * Created by:
 * @author iama0001
 */
public abstract class WeaponArt {

    private final int MANA_COST;

    /**
     * Constructor.
     *
     * @param manaCost the mana cost of the weapon art
     */
    public WeaponArt(int manaCost) {
        this.MANA_COST = manaCost;
    }

    /**
     * Getter for the mana cost of the weapon art.
     *
     * @return the mana cost of the weapon art
     */
    public int getManaCost() {
        return MANA_COST;
    }

    /**
     * Applies the effect of the weapon art to the actor wielding the weapon.
     *
     * @param actor the actor using the weapon art
     * @param target the target actor that is being attacked
     * @param map the game map
     * @return a string describing the effect of the weapon art
     */
    public abstract String applyEffect(Actor actor, Actor target, GameMap map);

    /**
     * Provides a description of the effect of the weapon art.
     *
     * @param attacker the actor using the weapon art
     * @param target the target actor that is being attacked
     * @return a string describing the effect of the weapon art
     */
    public abstract String effectDescription(Actor attacker, Actor target);
}
