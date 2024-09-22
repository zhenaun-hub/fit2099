package game.actors.enemies;

import game.actors.behaviours.WanderBehaviour;
import game.items.SingleUseConsumable;

public class Scarab extends ConsumableEnemy {
    /**
     * Constructor for an enemy with name, display character, and hit points.
     *
     * @param name        Name of the enemy.
     * @param displayChar Character used to represent the enemy on the map.
     * @param hitPoints   The enemy's starting hit points.
     */
    public Scarab() {
        super("Scarab", 'b', 25);
        this.addBehaviour(1, new WanderBehaviour());
    }
}
