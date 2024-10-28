package game.actors.summons.summonitems;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import game.actions.SummonAction;
import game.actors.Ability;
import game.actors.summons.Summonable;

/**
 * An abstract class that represents a SpiritItem that can be picked up and used to summon a spirit.
 * @author iama0001
 */

public abstract class SpiritItem extends Item implements Summonable {
    private final String name;
    private final int MANA_COST;

    /**
     * Constructor.
     * @param name The name of the SpiritItem.
     * @param displayChar The character that will represent the SpiritItem on the map.
     * @param manaCost The mana cost of the SpiritItem.
     */
    public SpiritItem(String name, char displayChar, int manaCost) {
        super(name, displayChar, true);
        this.name = name;
        this.MANA_COST = manaCost;
    }

    /**
     * Returns the name of the SpiritItem.
     * @return The name of the SpiritItem.
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Returns the mana cost of the SpiritItem.
     * @return The mana cost of the SpiritItem.
     */
    @Override
    public int getManaCost() {
        return MANA_COST;
    }


    /**
     * Returns a PickUpAction for the SpiritItem if the actor has the ability to use summon.
     * @param actor The actor that is picking up the SpiritItem.
     * @return A PickUpAction for the SpiritItem if the actor has the ability to use summon, null otherwise.
     */
    @Override
    public PickUpAction getPickUpAction(Actor actor) {
        if (actor.hasCapability(Ability.CAN_USE_SUMMON)) {
            return new PickUpAction(this);
        }
        return null;
    }

    /**
     * Returns a list of allowable actions for the actor.
     * @param actor The actor that is performing the actions.
     * @return A list of allowable actions for the actor.
     */
    @Override
    public ActionList allowableActions (Actor actor){
        ActionList actions = new ActionList();
        actions.add(new SummonAction(this));
        return actions;
    }
}






