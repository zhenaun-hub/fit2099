package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Player;
import game.actors.enemies.FurnaceGolem;
import game.actors.enemies.ManFly;
import game.actors.enemies.Scarab;
import game.actors.enemies.Spirit;
import game.items.FlaskOfHealing;
import game.items.FlaskOfRejuvenation;
import game.items.ShadowtreeFragment;
import game.positions.*;
import game.weapons.GreatKnife;
import game.weapons.ShortSword;
import game.weapons.weaponarts.LifeSteal;
import game.weapons.weaponarts.QuickStep;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;
import java.util.*;

/**
 * The main class to start the game.
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * @author iama0001
 * @author Noah Rodriguez
 */
public class Application {

    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(), new Wall(), new Floor(), new Puddle(),new PoisonSwamp());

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

        List<String> map2 = Arrays.asList(
                "###########........................##########",
                "#____#____#......................._____#____#",
                "#____#_.._#.#...~~~.......~~~....#____#____##",
                "###_~~____###...~~~..~~~..~~~...####______###",
                "###...____###..~~~~..~~~~..~~~...######_____#",
                "##~~###..####..~~~...~~~.....~~~..####..#####",
                "##__.....####..~~~.~~~~~..~~~....#####____###",
                "###..##..##.#..~~..~~~~~..~~~~....####~..####",
                "#....__..__.#..~~..~~~~~~..~~....__~~~~######",
                "###########....................##############"
        );

        List<String> map3 = Arrays.asList(
                "##++++++#####++++++++~~~~~++++",
                "##+++++++###+++++++++~~~~~++++",
                "##++++++++++++++++++~~~~~~~++~",
                "###+++++++++++++++.~~~~~~~~.~~",
                "~~~~~.+++++~~~++++~~~~~~~~~..~",
                "~~~~~~~~~~~~~~~++++~~~~+++~...",
                "~~~~+~~~~~~~~~~+++++~~~~~~~###",
                "+~~~~++####~~~~~++++##.~++~###",
                "++~~+++#####~~~~~++###++~~~###",
                "+~~++++######~~~~++###++~~~###"
        );

        List<String> map4 = Arrays.asList(
                "#################",
                "#~~~..........~~#",
                "#~~~...........~#",
                "#~~.............#",
                "#............~~~#",
                "#..........~~~~~#",
                "#######...#######"
        );

        GameMap gameMap = new GameMap("Gravesite Plain", groundFactory, map);
        GameMap gameMap2 = new GameMap("Belurat, Tower Settlement", groundFactory, map2);
        GameMap gameMap3 = new GameMap("Belurat, Sewers", groundFactory, map3);
        GameMap gameMap4 = new GameMap("Stagefront", groundFactory, map4);

        Map<GameMap, Location> mapToBeluratLocations = new HashMap<>();
        mapToBeluratLocations.put(gameMap2,gameMap2.at(20,9));
        mapToBeluratLocations.put(gameMap3,gameMap3.at(0,5));

        Map<GameMap, Location> mapToGraveSiteLocations = new HashMap<>();
        mapToGraveSiteLocations.put(gameMap,gameMap.at(44,3));
        
        Gate gateToBelurat = new Gate('H', mapToBeluratLocations, "Gate to " + gameMap2);
        Gate gateTowerGravesite = new Gate('H',mapToGraveSiteLocations, "Gate to " + gameMap);
        Gate gateSewersGravesite = new Gate('H', mapToGraveSiteLocations, "Gate to " + gameMap);
        Gate gateToStagefront = new Gate ('H', mapToBeluratLocations, "Gate to " + gameMap4);

        gameMap.at(7,4).setGround(gateToBelurat);
        gameMap2.at(20,9).setGround(gateTowerGravesite);
        gameMap3.at(0,5).setGround(gateSewersGravesite);
        gameMap.at(10,4).setGround(gateToStagefront);
        
        world.addGameMap(gameMap);
        world.addGameMap(gameMap2);
        world.addGameMap(gameMap3);
        world.addGameMap(gameMap4);

        Player player = new Player("Tarnished", '@', 150,100,5);

        Supplier<Actor> spiritSupplier = () -> new Spirit(player);
        double towerSpawnChance = 0.20; // 20% chance


        Supplier<Actor> manFlySupplier = () -> new ManFly(player);
        double sewerSpawnChance = 0.15; // 15% chance


        // Number of graveyards to place
        int numberOfGraveyards = 5; // Adjust as needed

        Random random = new Random();

        // For the tower map
        for (int i = 0; i < numberOfGraveyards; i++) {
            int x = random.nextInt(gameMap2.getXRange().max());
            int y = random.nextInt(gameMap2.getYRange().max());
            gameMap2.at(x, y).setGround(new Graveyard(towerSpawnChance, spiritSupplier));
        }

        // For the sewer map
        for (int i = 0; i < numberOfGraveyards; i++) {
            int x = random.nextInt(gameMap3.getXRange().max());
            int y = random.nextInt(gameMap3.getYRange().max());
            gameMap3.at(x, y).setGround(new Graveyard(sewerSpawnChance, manFlySupplier));
        }


        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }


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
