package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.ConsumeAction;

/**
 * Abstract class representing flasks that can be consumed by an actor.
 * <p>
 * A Flask can have multiple charges, and each use reduces the number of charges. Once the charges run out,
 * the flask will not be consumed, but a message indicating that it is empty will be displayed.
 * Subclasses should implement the {@link #applyEffect(Actor)} method to define the specific effect
 * the flask has when consumed.
 * </p>
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public abstract class Flask extends Item  {

    private String name;

    /**
     * Constructor.
     *
     * @param name the name of the flask
     * @param displayChar the character to use to represent this flask if it is on the ground
     * @param charges the number of charges the flask has
     */
    public Flask(String name, char displayChar, int charges) {
        super( name,displayChar, true);
        this.name = name;
        this.charges = charges;
    }


    /**
     * Consumes a charge from the flask, applying its effect to the actor if charges are available.
     * If the flask is empty, an empty message is returned.
     *
     * @param actor The actor consuming the flask.
     * @return A string describing the outcome of consuming the flask, either the applied effect or an empty message.
     */
//    @Override
//    public String consume(Actor actor) {
//        if (charges > 0) {
//            charges --;
//            return applyEffect(actor);
//        } else {
//            return name + " is empty.";
//        }
//    }

    /**
     * Abstract method that defines the effect of consuming the flask.
     * Subclasses must implement this to specify the behavior of the flask when consumed.
     *
     * @param actor The actor consuming the flask.
     * @return A string describing the effect applied to the actor.
     */
    abstract String applyEffect(Actor actor);


    /**
     * Returns the actions that the owner of the flask can perform, specifically the option to consume the flask.
     *
     * @param owner The actor that owns the flask.
     * @return An ActionList containing the consume action for the flask.
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return actions;
    }
}
