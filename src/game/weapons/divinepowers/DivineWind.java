package game.weapons.divinepowers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.Random;

public class DivineWind implements DivinePower {
    private Random random = new Random();
    private final String NAME = "Divine Wind";


    @Override
    public String applyPower(Actor actor, Actor target, GameMap map) {
        System.out.println("Divine wind 1");
        Random random = new Random();
        ArrayList<Exit> possibleExits = new ArrayList<>();

        for (Exit exit : map.locationOf(actor).getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor)) {
                possibleExits.add(exit);
            }
        }

        if (!possibleExits.isEmpty()) {
            Exit selectedExit = possibleExits.get(random.nextInt(possibleExits.size()));
            Location destination = selectedExit.getDestination();
            String direction = destination.toString();

            map.moveActor(target, destination);
            return powerDescription(actor) + direction;
        }
        else {
            return null;
        }

    }

    @Override
    public DivinePower transition() {
        double chance = random.nextDouble();
        if (chance < 0.30) {
            return new DivineFrost();
        } else {
            return new DivineLightning();
        }
    }

    @Override
    public String powerDescription(Actor attacker) {
        return NAME +" was used";
    }

    @Override
    public String getName() {
        return NAME;
    }

}
