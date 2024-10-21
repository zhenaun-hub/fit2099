package game.actors;

public class Snapshot {
    private int health;
    private int mana;
    private int strength;

    public Snapshot(int health, int mana, int strength) {
        this.health = health;
        this.mana = mana;
        this.strength = strength;
    }

    public int getHealth() {
        return health;
    }

    public int getMana() {
        return mana;
    }

    public int getStrength() {
        return strength;
    }
}
