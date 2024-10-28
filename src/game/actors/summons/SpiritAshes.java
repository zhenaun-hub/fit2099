package game.actors.summons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import game.actors.Status;
import game.actors.behaviours.SummonAttackBehaviour;
import game.actors.behaviours.SummonFollowBehaviour;

import java.util.HashMap;
import java.util.Map;

/**
 * An abstract class that represents SpiritAshes that can be summoned by the player.
 * SpiritAshes are spirits that are capable of following the player and attacking hostile actors.
 * @author iama0001
 */
public abstract class SpiritAshes extends Actor {
    /**
     * A map that stores the behaviours of the SpiritAshes.
     */
    protected Map<Integer, Behaviour> behaviours = new HashMap<>();
    private final int FIRST_PRIORITY = 1;
    private final int SECOND_PRIORITY = 2;
    private final Actor owner;


    /**
     * Constructor.
     * @param name The name of the SpiritAshes.
     * @param displayChar The character that represents the SpiritAshes.
     * @param hitPoints The hit points of the SpiritAshes.
     * @param actorToFollow The actor that the SpiritAshes will follow.
     */
    public SpiritAshes(String name, char displayChar, int hitPoints, Actor actorToFollow) {
        super(name, displayChar, hitPoints);
        this.behaviours.put(SECOND_PRIORITY, new SummonFollowBehaviour(actorToFollow));
        this.owner = actorToFollow;
    }

    /**
     * Returns the name of the SpiritAshes.
     * @return The name of the SpiritAshes.
     */
    public String getName() {
        return super.name;
    }

    /**
     * Assigns an enemy actor for the SpiritAshes spirit to follow and attack if they are adjacent to the spirit.
     * @param actor The actor that the SpiritAshes will follow and attack.
     * @param map The map that the SpiritAshes is in.
     */
    public void assignTarget(Actor actor, GameMap map) {
        for (Exit exit: map.locationOf(actor).getExits()){
            Location destination = exit.getDestination();
            if (destination.containsAnActor()) {
                Actor targetActor = destination.getActor();

                    if (targetActor.hasCapability(Status.PLAYER_CAN_SUMMON) && targetActor.hasCapability(Status.HOSTILE_TO_PLAYER)) {
                        this.behaviours.put(FIRST_PRIORITY, new SummonAttackBehaviour(targetActor));
                        this.behaviours.put(SECOND_PRIORITY, new SummonFollowBehaviour(targetActor));
                    }
            }
        }
    }

    /**
     * Despawns the SpiritAshes if the owner of the SpiritAshes is not in the map.
     * @param map The map that the SpiritAshes is in.
     */
    public void despawn(GameMap map) {
        if (!(map.contains(owner))) {
            map.removeActor(this);
            owner.removeCapability(Status.SUMMON_ACTIVE);
        }
    }

    /**
     * This method goes through all the list of behaviours to return an action and if none are available it returns the DoNothingAction.
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do interesting things in conjunction with Action.getNextAction()
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return an Action representing the Actor's choice based on the implemented behaviours
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        assignTarget(this, map);
        despawn(map);

        if (this.isConscious()) {

            for (Behaviour behaviour : behaviours.values()) {
                Action action = behaviour.getAction(this, map);
                if (action != null) {

                    if (!this.isConscious()) {
                        this.unconscious(map);
                        owner.removeCapability(Status.SUMMON_ACTIVE);
                        display.println(this + " has died.");
                    }

                    return action;
                }
            }
        }
        return new DoNothingAction();
    }

}

