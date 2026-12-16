/**
 * Player.java — Encapsulated RPG Hero Entity & Combat Interaction (Lesson 5.5, Parts 1, 2 & 4).
 *
 * Compile and test alongside Dice.java and Monster.java:
 *   javac Dice.java Player.java Monster.java
 *   java Player
 */
public class Player {

    // TODO (Part 1): Declare private instance variables for name, hitPoints, maxHitPoints,
    // strength, dexterity, intelligence, and constitution.

    /**
     * Constructs a {@code Player}. Defaults null or empty {@code name} to {@code "Hero"}.
     * Sets {@code hitPoints} to {@code Math.max(0, hp)} and {@code maxHitPoints} to
     * {@code Math.max(1, hp)} so even a 0-HP hero has a positive max HP ceiling.
     *
     * @param name  hero name
     * @param hp    starting and maximum hit points
     * @param str   strength score
     * @param dex   dexterity score
     * @param intel intelligence score
     * @param con   constitution score
     */
    public Player(String name, int hp, int str, int dex, int intel, int con) {
    }

    /**
     * Returns the hero's name.
     *
     * @return player name
     */
    public String getName() {
        return "";
    }

    /**
     * Returns current hit points.
     *
     * @return current HP
     */
    public int getHitPoints() {
        return 0;
    }

    /**
     * Returns maximum hit points.
     *
     * @return max HP
     */
    public int getMaxHitPoints() {
        return 0;
    }

    /**
     * Returns Strength score.
     *
     * @return strength
     */
    public int getStrength() {
        return 0;
    }

    /**
     * Returns Dexterity score.
     *
     * @return dexterity
     */
    public int getDexterity() {
        return 0;
    }

    /**
     * Returns Intelligence score.
     *
     * @return intelligence
     */
    public int getIntelligence() {
        return 0;
    }

    /**
     * Returns Constitution score.
     *
     * @return constitution
     */
    public int getConstitution() {
        return 0;
    }

    /**
     * Reports whether the hero is alive ({@code hitPoints > 0}).
     *
     * @return true if alive
     */
    public boolean isAlive() {
        return false;
    }

    /**
     * Sets {@code hitPoints} clamped to the inclusive range {@code [0, maxHitPoints]}.
     *
     * @param newHP target hit points
     */
    public void setHP(int newHP) {
    }

    /**
     * Subtracts {@code amount} from {@code hitPoints} via {@code setHP}.
     * Non-positive damage amounts are ignored.
     *
     * @param amount damage taken
     */
    public void takeDamage(int amount) {
    }

    /**
     * Adds {@code amount} to {@code hitPoints} via {@code setHP}.
     * Non-positive heal amounts are ignored.
     *
     * @param amount HP restored
     */
    public void heal(int amount) {
    }

    /**
     * Strikes {@code target} for {@code damage} HP if this hero is alive, {@code target}
     * is non-null and alive, and {@code damage > 0}.
     *
     * @param target monster to strike
     * @param damage damage to deal
     * @return true if the strike defeated {@code target} (dropped it to 0 HP); false otherwise
     */
    public boolean attackTarget(Monster target, int damage) {
        return false;
    }

    /**
     * Returns a formatted status line:
     * {@code "<name> \u2014 HP: <hitPoints>/<maxHitPoints>, STR:<strength> DEX:<dexterity> INT:<intelligence> CON:<constitution>"}.
     *
     * @return formatted hero summary
     */
    @Override
    public String toString() {
        return "";
    }

    // =========================================================================
    // PLAYER SANDBOX — Run `java Player` to test Parts 1 & 2!
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("   PLAYER ENTITY SANDBOX (Lesson 5.5)                     ");
        System.out.println("==========================================================");

        Player hero = new Player("Hero", 25, 14, 12, 16, 10);
        System.out.println("\n[Parts 1 & 2] Initialized: " + hero);
        hero.takeDamage(8);
        System.out.println("  After 8 dmg    -> " + hero.getHitPoints() + " HP (alive=" + hero.isAlive() + ")");
        hero.takeDamage(100);
        System.out.println("  After 100 dmg  -> " + hero.getHitPoints() + " HP (alive=" + hero.isAlive() + ")");
        hero.heal(15);
        System.out.println("  After +15 heal -> " + hero.getHitPoints() + " HP (alive=" + hero.isAlive() + ")");
        hero.heal(500);
        System.out.println("  After +500     -> " + hero.getHitPoints() + " HP (clamped to max!)");
    }
}
