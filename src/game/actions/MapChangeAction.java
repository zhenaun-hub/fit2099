package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Class that represents a MapChangAction
 * This class extends Action class
 * Created by:
 * @author Noah Rodriguez
 */
public class MapChangeAction extends Action {

    private final GameMap NEW_MAP;
    private final Location NEW_LOCATION;


    /**
     * Constructor for MapChangeAction
     * @param newMap the new map the action will lead to
     * @param newLocation the new location on the map the action will spawn the actor
     */
    public MapChangeAction(GameMap newMap, Location newLocation) {
        this.NEW_MAP = newMap;
        this.NEW_LOCATION = newLocation;
    }

    /**
     * Execute the action when selected in the menu
     * Removes the actor from the current map and add them to the
     * new map at a particular location
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return
     */
    @Override
    public String execute (Actor actor, GameMap map) {
        map.removeActor(actor);
        NEW_MAP.addActor(actor, NEW_LOCATION);
        return actor + " moves to " + NEW_MAP;
    }

    /**
     * Description to show in the menu when action can be performed
     * @param actor The actor performing the action.
     * @return string description
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " enters through the gate to " + NEW_MAP;
    }
}
