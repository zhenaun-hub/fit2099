package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class MapChangeAction extends Action {

    private final GameMap NEW_MAP;
    private final Location NEW_LOCATION;


    public MapChangeAction(GameMap newMap, Location newLocation) {
        this.NEW_MAP = newMap;
        this.NEW_LOCATION = newLocation;
    }

    @Override
    public String execute (Actor actor, GameMap map) {
        map.removeActor(actor);
        NEW_MAP.addActor(actor, NEW_LOCATION);
        return actor + " moves to " + NEW_MAP;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " enters through the gate to " + NEW_MAP;
    }
}
