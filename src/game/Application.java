package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Player;
import game.actors.SuspiciousTrader;
import game.actors.enemies.*;
import game.actors.summons.*;
import game.actors.summons.summonitems.BlackKnifeTicheItem;
import game.actors.summons.summonitems.JellyfishItem;
import game.actors.summons.summonitems.WolfItem;
import game.items.FlaskOfHealing;
import game.items.FlaskOfRejuvenation;
import game.items.ShadowtreeFragment;
import game.items.*;
import game.positions.*;
import game.weapons.GreatKnife;
import game.weapons.ShortSword;
import game.weapons.weaponarts.LifeSteal;
import game.weapons.weaponarts.Memento;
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
 * @author Zhen Aun Lim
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

        GameMap gravesitePlain = new GameMap("Gravesite Plain", groundFactory, map);
        GameMap belurateTower = new GameMap("Belurat, Tower Settlement", groundFactory, map2);
        GameMap beluratSewers = new GameMap("Belurat, Sewers", groundFactory, map3);
        GameMap stageFront = new GameMap("Stagefront", groundFactory, map4);

        Map<GameMap, Location> mapToBeluratLocations = new HashMap<>();
        mapToBeluratLocations.put(belurateTower,belurateTower.at(20,9));
        mapToBeluratLocations.put(beluratSewers,beluratSewers.at(0,5));

        Map<GameMap, Location> mapToGraveSiteLocations = new HashMap<>();
        mapToGraveSiteLocations.put(gravesitePlain,gravesitePlain.at(44,3));

        Map<GameMap, Location> mapToStageFront = new HashMap<>();
        mapToStageFront.put(stageFront,stageFront.at(7,6));

        Map<GameMap, Location> mapToBeluratTowerNorth = new HashMap<>();
        mapToBeluratTowerNorth.put(belurateTower,belurateTower.at(21,0));

        Gate gateToBelurat = new Gate('H', mapToBeluratLocations, "Gate to " + belurateTower);
        Gate gateTowerGravesite = new Gate('H',mapToGraveSiteLocations, "Gate to " + gravesitePlain);
        Gate gateSewersGravesite = new Gate('H', mapToGraveSiteLocations, "Gate to " + gravesitePlain);
        Gate gateToStagefront = new Gate ('H', mapToStageFront, "Gate to " + stageFront);
        Gate gateToBeluratTowerNorth = new Gate('H',mapToBeluratTowerNorth, "Gate to " + belurateTower);

        gravesitePlain.at(44,4).setGround(gateToBelurat);
        belurateTower.at(20,9).setGround(gateTowerGravesite);
        beluratSewers.at(0,5).setGround(gateSewersGravesite);
        belurateTower.at(21,0).setGround(gateToStagefront);
        
        world.addGameMap(gravesitePlain);
        world.addGameMap(belurateTower);
        world.addGameMap(beluratSewers);
        world.addGameMap(stageFront);

        Player player = new Player("Tarnished", '@', 150,100,5);

        Supplier<Actor> spiritSupplier = () -> new Spirit(player);
        double towerSpawnChance = 0.20; // 20% chance


        Supplier<Actor> manFlySupplier = () -> new ManFly(player);
        double sewerSpawnChance = 0.15; // 15% chance

        // Create 3 different instances of spirit summon items
        Supplier<Actor> wolfSupplier = () -> new WolfSpirit(player);
        WolfItem wolfItem = new WolfItem(wolfSupplier);
        gravesitePlain.at(8, 7).addItem(wolfItem);

        Supplier<Actor> jellyfishSupplier = () -> new JellyfishSpirit(player);
        JellyfishItem jellyfishItem = new JellyfishItem(jellyfishSupplier);
        gravesitePlain.at(10, 8).addItem(jellyfishItem);

        Supplier<Actor> blackKnifeTicheSupplier = () -> new BlackKnifeTicheSpirit(player);
        BlackKnifeTicheItem blackKnifeTicheItem = new BlackKnifeTicheItem(blackKnifeTicheSupplier);
        gravesitePlain.at(12, 9).addItem(blackKnifeTicheItem);

        // Number of graveyards to place
        int numberOfGraveyards = 5; // Adjust as needed

        Random random = new Random();

        // For the tower map
        for (int i = 0; i < numberOfGraveyards; i++) {
            int x = random.nextInt(belurateTower.getXRange().max());
            int y = random.nextInt(belurateTower.getYRange().max());
            belurateTower.at(x, y).setGround(new Graveyard(towerSpawnChance, spiritSupplier));
        }

        // For the sewer map
        for (int i = 0; i < numberOfGraveyards; i++) {
            int x = random.nextInt(beluratSewers.getXRange().max());
            int y = random.nextInt(beluratSewers.getYRange().max());
            beluratSewers.at(x, y).setGround(new Graveyard(sewerSpawnChance, manFlySupplier));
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


        world.addPlayer(player, gravesitePlain.at(7, 4));

        gravesitePlain.at(6,5).addItem(new FlaskOfHealing());
        gravesitePlain.at(8,5).addItem(new FlaskOfRejuvenation());

        gravesitePlain.at(15,  8).addItem(new ShadowtreeFragment());
        gravesitePlain.at(20,  3).addItem(new ShadowtreeFragment());
        gravesitePlain.at(2,  5).addItem(new ShadowtreeFragment());
        gravesitePlain.at(30,  5).addItem(new ShadowtreeFragment());
        gravesitePlain.at(40,  5).addItem(new ShadowtreeFragment());

        gravesitePlain.at(6, 8).addItem(new ShortSword(new QuickStep()));
        gravesitePlain.at(8, 8).addItem(new GreatKnife(new LifeSteal()));
        gravesitePlain.at(9, 9).addItem(new GreatKnife(new QuickStep()));
        gravesitePlain.at(12, 7).addItem(new GreatKnife(new Memento()));


        gravesitePlain.at(42, 4).addActor(new FurnaceGolem(player));
        stageFront.at(7,2).addActor(new DivineBeastDancingLion(player, gateToBeluratTowerNorth));




//        //for testing A3 Req 2
//        player.addItemToInventory(new RemembranceOfFurnaceGolem());
//        player.addItemToInventory(new RemembranceOfDancingLion());

        // Add the Suspicious Trader inside the small shack where the player starts
        gravesitePlain.at(6, 4).addActor(new SuspiciousTrader());

        world.run();
    }
}
