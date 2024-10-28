package game.positions;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import java.util.Map;

/**
 * Class that represents a Gate object
 * A Gate is a ground in the map that allows a user the option to go to a new map
 * Created by:
 * @author Noah Rodriguez
 */
public class Gate extends Ground {

    private final Map<GameMap,Location> MAP_LOCATION_TO_MAP;

    /**
     * Constructor for Gate class
     *
     * @param displayChar character to display for this type of terrain
     * @param mapLocationMap HashMap for GameMap, Location to obtain what location the player should spawn on the given Map
     * @param name name of the gate
     */
    public Gate(char displayChar, Map<GameMap,Location> mapLocationMap, String  name) {
        super(displayChar, name);
        this.MAP_LOCATION_TO_MAP = mapLocationMap;
    }


    /**
     * Add MapChangeAction to each Map of GameMap to Location to be able ot be selected
     * in the game menu
     *
     * @param actor     the Actor acting
     * @param location  the current Location
     * @param direction the direction of the Ground from the Actor
     * @return the actions that can be performed from the gate
     */
    @Override
    public ActionList allowableActions (Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        for(Map.Entry<GameMap,Location> entry : MAP_LOCATION_TO_MAP.entrySet()) {
            GameMap map = entry.getKey();
            String description = "to " + map.toString();
            Location newLocation = entry.getValue();
            actions.add(new MoveActorAction(newLocation,description));

        }

        return actions;
    }


}
