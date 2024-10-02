package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

/**
 * Class representing a Flask of Rejuvenation, which restores mana to the actor when consumed.
 * The flask has 3 charges, and each use restores 100 mana points to the actor.
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class FlaskOfRejuvenation extends MultiUseConsumable {
    /**
     * Amount of mana points restored by the flask.
     */
    private final int healAmount = 100;

    /**
     * Constructor to create a Flask of Rejuvenation.
     * The flask starts with 3 charges and restores 100 mana points when consumed.
     */
    public FlaskOfRejuvenation() {
        super("Flask of Rejuvenation", 'o', 3);
    }

    /**
     * When the flask is consumed, the actor's mana is increased by 100 points.
     *
     * @param actor The actor consuming the Flask of Rejuvenation.
     * @return A string describing the effect applied to the actor, indicating that they feel rejuvenated.
     */
    @Override
    String applyEffect(Actor actor) {
        actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, healAmount);
        return "Flask of Rejuvenation is consumed by " + actor + ". " + actor + " feels rejuvenated.";
    }

}
