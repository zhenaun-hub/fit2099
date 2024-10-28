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

public abstract class SpiritAshes extends Actor {
    protected Map<Integer, Behaviour> behaviours = new HashMap<>();
    private final int FIRST_PRIORITY = 1;
    private final int SECOND_PRIORITY = 2;
    private final Actor owner;



    public SpiritAshes(String name, char displayChar, int hitPoints, Actor actorToFollow) {
        super(name, displayChar, hitPoints);
        this.behaviours.put(SECOND_PRIORITY, new SummonFollowBehaviour(actorToFollow));
        this.owner = actorToFollow;
    }

    public String getName() {
        return super.name;
    }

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

    public void despawn(GameMap map) {
        if (!(map.contains(owner))) {
            map.removeActor(this);
            owner.removeCapability(Status.SUMMON_ACTIVE);
        }
    }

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

