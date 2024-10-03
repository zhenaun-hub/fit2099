package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.PlayerStats;

/**
 * Class representing the Shadowtree Fragment, a consumable item that enhances the player's attributes.
 * Once consumed, it increases the player's maximum health, mana, and strength, and is removed from the inventory.
 *
 * Created by:
 * @author Zhen Aun Lim
 * @version 1.0
 */
public class ShadowtreeFragment extends SingleUseConsumable  {
    /**
     * Constructor to create a Shadowtree Fragment.
     * The fragment is represented by the character 'e' and can be consumed by the player.
     */
    public ShadowtreeFragment() {
        super("Shadowtree Fragment", 'e');
    }

//    /**
//     * Defines the allowable actions for the Shadowtree Fragment.
//     * The fragment can be consumed by the owner to enhance their attributes.
//     *
//     * @param owner the actor owning the Shadowtree Fragment.
//     * @return an ActionList containing the {@link ConsumeAction} for this item.
//     */
//    @Override
//    public ActionList allowableActions(Actor owner) {
//        ActionList actions = new ActionList();
//        actions.add(new ConsumeAction(this));
//        return actions;
//    }

    /**
     * Consumes the Shadowtree Fragment and removes it from the actor's inventory.
     * Consuming the fragment increases the player's maximum health, mana, and strength.
     *
     * @param actor the actor consuming the fragment.
     * @return a string indicating the Shadowtree Fragment has been consumed and the player's attributes have been enhanced.
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 50);  // Increase max health
        actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, 25);    // Increase max mana
        actor.modifyAttributeMaximum(PlayerStats.STRENGTH, ActorAttributeOperations.INCREASE, 5);         // Increase strength
        actor.removeItemFromInventory(this);
        return "Shadowtree Fragment consumed by " + actor + ". " + actor + " feels stronger.";
    }
}
