/**
 * Adventurer.java — Encapsulated Backpack, Gold Economy & HP Guardrails (Lesson 5.3).
 *
 * Run the built-in Adventurer Guardrails Bench BEFORE unlocking AdventurerCheck:
 *   javac Adventurer.java
 *   java Adventurer
 */
public class Adventurer {

    // TODO (Part 1): Declare private instance variables for name, hp, maxHp,
    // gold, currentWeight, and maxWeight.

    /**
     * Constructs an {@code Adventurer} with full HP, 0 gold, and an empty backpack.
     * If {@code name} is null or empty, defaults to {@code "Hero"}. Clamps {@code maxHp < 1}
     * to 1 and {@code maxWeight < 0} to 0.
     *
     * @param name      adventurer name
     * @param maxHp     maximum hit points (at least 1)
     * @param maxWeight backpack capacity (0 or greater)
     */
    public Adventurer(String name, int maxHp, int maxWeight) {
    }

    /**
     * Returns the adventurer's name.
     *
     * @return adventurer name
     */
    public String getName() {
        return "";
    }

    /**
     * Returns current hit points.
     *
     * @return current HP
     */
    public int getHp() {
        return 0;
    }

    /**
     * Returns maximum hit points.
     *
     * @return max HP
     */
    public int getMaxHp() {
        return 0;
    }

    /**
     * Returns current gold pieces.
     *
     * @return gold balance
     */
    public int getGold() {
        return 0;
    }

    /**
     * Returns current total backpack weight.
     *
     * @return current weight
     */
    public int getCurrentWeight() {
        return 0;
    }

    /**
     * Returns maximum backpack weight capacity.
     *
     * @return max weight
     */
    public int getMaxWeight() {
        return 0;
    }

    /**
     * Reports whether the adventurer is alive ({@code hp > 0}).
     *
     * @return true if hp is strictly positive
     */
    public boolean isAlive() {
        return false;
    }

    /**
     * Attempts to place an item of {@code itemWeight} into the backpack. Rejects
     * non-positive weights and items that would exceed {@code maxWeight}.
     *
     * @param itemWeight weight of item to add
     * @return true if added; false if rejected (state unchanged)
     */
    public boolean addItem(int itemWeight) {
        return false;
    }

    /**
     * Attempts to remove {@code itemWeight} from the backpack. Rejects non-positive
     * weights and weights exceeding {@code currentWeight}.
     *
     * @param itemWeight weight of item to drop
     * @return true if removed; false if rejected (state unchanged)
     */
    public boolean dropItem(int itemWeight) {
        return false;
    }

    /**
     * Attempts to add {@code amount} gold. Rejects non-positive amounts.
     *
     * @param amount gold to add
     * @return true if added; false if rejected
     */
    public boolean addGold(int amount) {
        return false;
    }

    /**
     * Attempts to spend {@code amount} gold. Rejects non-positive amounts and
     * amounts exceeding {@code gold}.
     *
     * @param amount gold to spend
     * @return true if spent; false if rejected (gold unchanged)
     */
    public boolean spendGold(int amount) {
        return false;
    }

    /**
     * Applies {@code amount} damage to {@code hp}, clamping at 0. Non-positive
     * damage amounts are ignored.
     *
     * @param amount damage taken
     */
    public void takeDamage(int amount) {
    }

    /**
     * Restores {@code amount} HP up to {@code maxHp}. Non-positive amounts are ignored,
     * and a fallen adventurer ({@code !isAlive()}) cannot be healed.
     *
     * @param amount HP to restore
     */
    public void heal(int amount) {
    }

    /**
     * Returns a formatted summary:
     * {@code "<name> [HP:<hp>/<maxHp> | Gold:<gold> | Pack:<currentWeight>/<maxWeight>]"}.
     *
     * @return formatted adventurer status
     */
    @Override
    public String toString() {
        return "";
    }

    // =========================================================================
    // ADVENTURER GUARDRAILS BENCH — Run `java Adventurer` to test!
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("   ADVENTURER GUARDRAILS BENCH (Lesson 5.3)               ");
        System.out.println("==========================================================");

        Adventurer hero = new Adventurer("Rowan", 25, 20);
        System.out.println("\n[Part 1] Initialized: " + hero + " | alive=" + hero.isAlive());
        System.out.println("  Invalid ctor -> " + new Adventurer("", -5, -10));

        System.out.println("\n[Part 2] Backpack Guardrails (maxWeight=20):");
        System.out.println("  addItem(12) -> " + hero.addItem(12) + " | weight=" + hero.getCurrentWeight());
        System.out.println("  addItem(10) -> " + hero.addItem(10) + " | weight=" + hero.getCurrentWeight());
        System.out.println("  addItem(8)  -> " + hero.addItem(8) + " | weight=" + hero.getCurrentWeight());
        System.out.println("  dropItem(5) -> " + hero.dropItem(5) + " | weight=" + hero.getCurrentWeight());

        System.out.println("\n[Part 3] Gold Economy Guardrails:");
        System.out.println("  addGold(50)    -> " + hero.addGold(50) + " | gold=" + hero.getGold());
        System.out.println("  addGold(-20)   -> " + hero.addGold(-20) + " | gold=" + hero.getGold());
        System.out.println("  spendGold(30)  -> " + hero.spendGold(30) + " | gold=" + hero.getGold());
        System.out.println("  spendGold(100) -> " + hero.spendGold(100) + " | gold=" + hero.getGold());

        System.out.println("\n[Part 4] HP Invariants:");
        hero.takeDamage(10);
        System.out.println("  after 10 dmg  -> " + hero);
        hero.heal(50);
        System.out.println("  after heal 50 -> " + hero);
        hero.takeDamage(999);
        System.out.println("  after 999 dmg -> " + hero + " | alive=" + hero.isAlive());
        hero.heal(10);
        System.out.println("  heal while 0  -> " + hero + " (must stay 0/25!)");
    }
}
