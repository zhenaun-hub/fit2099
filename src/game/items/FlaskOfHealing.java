package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import game.actions.ConsumeAction;

/**
 * Class representing a Flask of Healing, which heals the actor when consumed.
 * The flask has 5 charges, and each use restores 150 hit points to the actor.
 * <p>
 * Created by:
 *
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class FlaskOfHealing extends Flask {
    /**
     * Amount of hit points healed by the flask.
     */
    private final int healAmount = 150;


    /**
     * Constructor to create a Flask of Healing.
     * The flask starts with 5 charges and heals 150 hit points when consumed.
     */
    public FlaskOfHealing() {
        super("Flask of Healing", 'u', 5);
    }

    /**
     * When the flask is consumed, the actor is healed by 150 hit points.
     *
     * @param actor The actor consuming the Flask of Healing.
     * @return A string describing the effect applied to the actor, indicating that they have been healed.
     */
    @Override
    String applyEffect(Actor actor) {
        actor.heal(healAmount);
        return "Flask of Healing is consumed by " + actor + ". " + actor + " is healed.";
    }




}
