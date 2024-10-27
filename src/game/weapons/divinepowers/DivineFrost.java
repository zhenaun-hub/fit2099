package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.positions.Surface;

import java.util.ArrayList;
import java.util.List;

/**
 * Class that represents the Divine Frost Power
 * Created by:
 * @author Noah Rodriguez
 */
public class DivineFrost implements DivinePower{
    private final String NAME = "Divine Frost";
    private final Display display = new Display();

    /**
     * If target is on a body of water, drop all
     * items the target has in their inventory
     *
     * @param actor - actor using the divine power
     * @param target - actor using the divine power on
     * @param map - map of where the actor is
     */
    @Override
    public void applyPower(Actor actor, Actor target, GameMap map) {
        display.println(powerDescription());
        Location targetLocation = map.locationOf(target);
        if (isGroundWater(targetLocation)) {
            List<Item> targetInventory = new ArrayList<>(target.getItemInventory());
            for (Item item : targetInventory) {
                item.getDropAction(actor).execute(target,map);

            }
            display.println(target + " has slipped and dropped all their items!");
        } else {
            display.println(target + " is not standing on water. " + NAME + " has no effect!");
        }
    }

    /**
     * Transition to Divine Wind power
     * @return
     */
    @Override
    public DivinePower transition() {
        return new DivineWind();
    }

    /**
     * Return name of Divine Frost
     * @return
     */
    @Override
    public String getName() {
        return NAME;
    }

    private Boolean isGroundWater(Location location) {
        return location.getGround().hasCapability(Surface.WATER);
    }

    /**
     * Long description of Divine Frost
     * @return
     */
    @Override
    public String powerDescription() {
        return "The air turns bitter, and the land shudders beneath an ancient cold. " +
                "Frost grips all in its chilling embrace. " +
                "The cold seizes the water beneath, and the ground betrays your footing.";


    }
}
