package game.positions;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.MapChangeAction;

public class Gate extends Ground {

    private final GameMap NEW_MAP;
    private final Location NEW_LOCATION;


    /**
     * Constructor.
     *
     * @param displayChar character to display for this type of terrain
     * @param name
     */
    public Gate(char displayChar, GameMap newMap, Location newLocation, String name) {
        super(displayChar, name);
        this.NEW_MAP = newMap;
        this.NEW_LOCATION = newLocation;
    }


    @Override
    public ActionList allowableActions (Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        actions.add(new MapChangeAction(NEW_MAP,NEW_LOCATION));
        return actions;
    }


}
