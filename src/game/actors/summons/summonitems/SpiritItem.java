package game.actors.summons.summonitems;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import game.actions.SummonAction;
import game.actors.Ability;
import game.actors.summons.Summonable;


public abstract class SpiritItem extends Item implements Summonable {
    private final String name;
    private final int MANA_COST;

    public SpiritItem(String name, char displayChar, int manaCost) {
        super(name, displayChar, true);
        this.name = name;
        this.MANA_COST = manaCost;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getManaCost() {
        return MANA_COST;
    }


    @Override
    public PickUpAction getPickUpAction(Actor actor) {
        if (actor.hasCapability(Ability.CAN_USE_SUMMON)) {
            return new PickUpAction(this);
        }
        return null;
    }

    @Override
    public ActionList allowableActions (Actor actor){
        ActionList actions = new ActionList();
        actions.add(new SummonAction(this));
        return actions;
    }
}






