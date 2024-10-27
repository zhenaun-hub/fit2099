package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.DropAction;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.positions.Surface;

import java.util.ArrayList;
import java.util.List;

public class DivineFrost implements DivinePower{
    private final String NAME = "Divine Frost";
    private final Display display = new Display();

    @Override
    public String applyPower(Actor actor, Actor target, GameMap map) {
        System.out.println("Divine frost 1");
        Location targetLocation = map.locationOf(target);
        if (isGroundWater(targetLocation)) {
            List<Item> targetInventory = new ArrayList<>(target.getItemInventory());
            for (Item item : targetInventory) {
                item.getDropAction(actor).execute(target,map);

            }
            display.println(target + " has slipped and dropped all their items!");
        } else {
            display.println(target + " is not standing on water." + NAME + " has no effect!");
        }
        return "null";
    }

    @Override
    public DivinePower transition() {
        return new DivineWind();
    }

    @Override
    public String powerDescription(Actor attacker) {
        return NAME + " was used.";
    }

    @Override
    public String getName() {
        return NAME;
    }

    private Boolean isGroundWater(Location location) {
        return location.getGround().hasCapability(Surface.WATER);
    }

}
