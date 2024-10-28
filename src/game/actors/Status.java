package game.actors;

/**
 * Use this enum class to represent a status.
 * Example #1: if the player is sleeping, you can attack a Status.SLEEP to the player class
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author Zhen Aun Lim
 * @version 2.0
 */
public enum Status {
    HOSTILE_TO_ENEMY,
    HOSTILE_TO_PLAYER,
    FIRE_RESISTANT,
    POISON_RESISTANT,
    CANNOT_ENTER_FLOOR,
    PLAYER_CAN_SUMMON,
    SUMMON_ACTIVE,
    FRIENDLY
}
