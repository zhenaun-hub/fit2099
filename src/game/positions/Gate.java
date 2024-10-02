package game.positions;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.MapChangeAction;

import java.util.ArrayList;

/**
 * Class that represents a Gate object
 * A Gate is a ground in the map that allows a user the option to go to a new map
 * Created by:
 * @author Noah Rodriguez
 */
public class Gate extends Ground {

    private final ArrayList<GameMap> NEW_MAPS;
    private final Location NEW_LOCATION;


    /**
     * Constructor for Gate class
     *
     * @param displayChar character to display for this type of terrain
     * @param newMap the map that the gate will lead to
     * @param newLocation the position on the new map where the actor will spawn
     * @param name name of the gate
     */
    public Gate(char displayChar, ArrayList<GameMap> newMap, Location newLocation, String name) {
        super(displayChar, name);
        this.NEW_MAPS = newMap;
        this.NEW_LOCATION = newLocation;
    }


    /**
     *
     * @param actor     the Actor acting
     * @param location  the current Location
     * @param direction the direction of the Ground from the Actor
     * @return the actions that can be performed from the gate
     */
    @Override
    public ActionList allowableActions (Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        for (GameMap map: NEW_MAPS ) {
            actions.add(new MapChangeAction(map,NEW_LOCATION));
        }
        return actions;
    }


}
