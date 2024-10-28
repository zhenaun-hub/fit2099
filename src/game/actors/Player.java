package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.FancyMessage;
import game.actors.memento.PlayerMementoData;
import game.actors.memento.MementoManager;
import game.weapons.BareFist;


/**
 * Class representing the Player.
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * @author Zhen Aun Lim
 * @version 2.0
 */
public class Player extends Actor implements Targetable {

    /**
     * Constructor.
     * Initializes the player's attributes(hitpoints, mana, strength) and capabilities.
     * Adds the capability to wield a weapon and sets the player's intrinsic weapon to BareFist.
     * The player is also hostile to enemies.
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     * @param mana        Player's starting mana
     * @param strength    Player's starting strength
     */
    public Player(String name, char displayChar, int hitPoints, int mana, int strength) {
        super(name, displayChar, hitPoints);
        this.addAttribute(BaseActorAttributes.MANA, new BaseActorAttribute(mana));
        this.addAttribute(PlayerStats.STRENGTH, new BaseActorAttribute(strength));
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        this.addCapability(Ability.CAN_WIELD_WEAPON);
        this.addCapability(Ability.CAN_USE_SUMMON);
        this.setIntrinsicWeapon(new BareFist());
        MementoManager.registerMementoData(this, new PlayerMementoData());
    }

    /**
     * Display the player's attributes at the beginning of each turn.
     *
     * @param display the Display object to show information in the console
     */
    private void displayAttributes(Display display) {
        display.println("Tarnished (" + this.getAttribute(BaseActorAttributes.HEALTH) + "/" + this.getAttributeMaximum(BaseActorAttributes.HEALTH) + ")");
        display.println("Mana: (" + this.getAttribute(BaseActorAttributes.MANA) + "/" + this.getAttributeMaximum(BaseActorAttributes.MANA) + ")");
        display.println("Strength: " + this.getAttribute(PlayerStats.STRENGTH));
    }

    /**
     * Defines the player's actions during their turn.
     *
     * @param actions    List of available actions for the player to choose from.
     * @param lastAction The last action performed by the player, used to handle multi-turn actions.
     * @param map        The current game map.
     * @param display    The Display object for showing the player's options and status.
     * @return The action the player chooses to take.
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        //display the player's hit points, mana and strength
        displayAttributes(display);

        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }

    /**
     * Handles the player's death.
     * When the player dies, the "YOU DIED" message is displayed and the player is removed from the map.
     *
     *
     * @param actor The actor that caused the player's death.
     * @param map   The current game map.
     * @return A message describing the player's demise.
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        // Print the "YOU DIED" message before removing the player from the map
        for (String line : FancyMessage.YOU_DIED.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        map.removeActor(this);
        return this + " met their demise in the hand of " + actor;    }

    /**
     * Handles the player's death.
     * When the player dies from natural causes, the "YOU DIED" message is displayed and the player is removed from the map.
     *
     *
     * @param map   The current game map.
     * @return A message describing the player's demise.
     */
    @Override
    public String unconscious(GameMap map) {

        for (String line : FancyMessage.YOU_DIED.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        super.unconscious(map);
        return this + " ceased to exist.";
    }

    @Override
    public Location getLocation(GameMap map) {
        return map.locationOf(this);
    }

    /**
     * Can be attacked by enemies AttackBehaviour
     */
    @Override
    public boolean isAttackable() {
        return true;
    }

    /**
     * Can be followed by enemies FollowBehaviour
     */
    @Override
    public boolean isFollowable() {
        return true;
    }

    @Override
    public Actor getActor() {
        return this;
    }
}

