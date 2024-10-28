package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Ability;
import game.actors.Status;
import game.actors.summons.Summonable;

/**
 * An action that allows an actor to summon a spirit.
 * @see Summonable
 * @author iama0001
 */
public class SummonAction extends Action {
    private final Summonable summonable;

    /**
     * Constructor.
     * @param summonable The summonable to be summoned.
     */
    public SummonAction(Summonable summonable) {
        this.summonable = summonable;
    }

    /**
     * Executes the action of summoning the spirit.
     * @param actor The actor that is summoning the spirit.
     * @param map The map that the actor is on.
     * @return A string describing the result of the action.
     */
    @Override
    public String execute(Actor actor, GameMap map) {

        if (actor.getAttribute(BaseActorAttributes.MANA) >= summonable.getManaCost()) {
            if ((actor.hasCapability(Ability.CAN_USE_SUMMON)) && (!actor.hasCapability(Status.SUMMON_ACTIVE))) {
                summonable.summon(actor, map);
                actor.addCapability(Status.SUMMON_ACTIVE);
                return actor + " has summoned " + summonable.getName() + " spirit";
            }
            return "You cannot use the summon ability now!";

        }
        return "You do not have enough mana to use that ability!";
    }

    /**
     * Returns a string describing the action.
     * @param actor The actor that is summoning the spirit.
     * @return A string describing the action.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " summons " + summonable.getName() + " spirit";
    }
}
