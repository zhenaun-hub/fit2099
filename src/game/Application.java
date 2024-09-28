package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Player;
import game.actors.enemies.FurnaceGolem;
import game.items.FlaskOfHealing;
import game.items.FlaskOfRejuvenation;
import game.items.ShadowtreeFragment;
import game.positions.Dirt;
import game.positions.Floor;
import game.positions.Puddle;
import game.positions.Wall;
import game.weapons.GreatKnife;
import game.weapons.ShortSword;
import game.weapons.weaponarts.LifeSteal;
import game.weapons.weaponarts.QuickStep;

import java.util.Arrays;
import java.util.List;

/**
 * The main class to start the game.
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * @author iama0001
 */
public class Application {

    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(),
                new Wall(), new Floor(), new Puddle());

        List<String> map = Arrays.asList(
                "..........~~~~~~~...~~~~~~~......~...........",
                "~..........~~~~~....~~~~~~...................",
                "~~.........~~~~.....~~~~~~...................",
                "~~~..#####..~~.....~~~~~~~...................",
                "~~~..#___#........~~~~~~~~~..................",
                "~~~..#___#.......~~~~~~.~~~..................",
                "~~~..##_##......~~~~~~.......................",
                "~~~~...........~~~~~~~...........~~..........",
                "~~~~~.........~~~~~~~~.......~~~~~~~.........",
                "~~~~~~.......~~~~~~~~~~.....~~~~~~~~.........");

        GameMap gameMap = new GameMap("Gravesite Plain", groundFactory, map);
        world.addGameMap(gameMap);

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        Player player = new Player("Tarnished", '@', 150,100,5);
        world.addPlayer(player, gameMap.at(7, 4));

        gameMap.at(6,5).addItem(new FlaskOfHealing());
        gameMap.at(8,5).addItem(new FlaskOfRejuvenation());

        gameMap.at(15,  8).addItem(new ShadowtreeFragment());
        gameMap.at(20,  3).addItem(new ShadowtreeFragment());
        gameMap.at(2,  5).addItem(new ShadowtreeFragment());
        gameMap.at(30,  5).addItem(new ShadowtreeFragment());
        gameMap.at(40,  5).addItem(new ShadowtreeFragment());

        gameMap.at(6, 8).addItem(new ShortSword(new QuickStep()));
        gameMap.at(8, 8).addItem(new GreatKnife(new LifeSteal()));
        gameMap.at(9, 9).addItem(new GreatKnife(new QuickStep()));

        gameMap.at(42, 4).addActor(new FurnaceGolem(player));

        world.run();
    }
}
