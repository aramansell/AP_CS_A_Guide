/**
 * Enemy.java — Overloaded Constructors, Level Scaling & Copy Constructors (Lesson 5.2).
 *
 * Run the built-in Enemy Factory Bench BEFORE unlocking EnemyCheck:
 *   javac Enemy.java
 *   java Enemy
 */
public class Enemy {

    // TODO (Part 1): Declare private instance variables for type, level, hp, maxHp,
    // attack, defense, and weaponName.

    /**
     * Primary constructor. Resolves parameter shadowing with {@code this}, validates inputs
     * (null or empty {@code type} defaults to {@code "Goblin"}, {@code level < 1} clamps to 1,
     * null or empty {@code weaponName} defaults to {@code "Claws"}), and scales base stats
     * deterministically by level:
     * Goblin (10/3/2, +0.5x per level above 1), Skeleton (15/5/3, +0.3x per level above 1),
     * Dragon (50/12/8, +1.0x per level above 1); unknown types keep their name and use Goblin scaling.
     *
     * @param type       enemy archetype ("Goblin", "Skeleton", "Dragon", or custom)
     * @param level      enemy level (1 or greater)
     * @param weaponName equipped weapon name
     */
    public Enemy(String type, int level, String weaponName) {
    }

    /**
     * Two-argument constructor that equips a default {@code "Iron Blade"}.
     * Chain to the primary constructor via {@code this(...)}.
     *
     * @param type  enemy archetype
     * @param level enemy level
     */
    public Enemy(String type, int level) {
    }

    /**
     * One-argument constructor for a level-1 enemy equipped with {@code "Iron Blade"}.
     * Chain to another constructor via {@code this(...)}.
     *
     * @param type enemy archetype
     */
    public Enemy(String type) {
    }

    /**
     * No-argument constructor for a default level-1 {@code "Goblin"} with {@code "Rusty Dagger"}.
     * Chain via {@code this(...)}.
     */
    public Enemy() {
    }

    /**
     * Copy constructor that duplicates all fields of {@code other} (including current {@code hp})
     * into an independent instance. If {@code other} is null, constructs the default Goblin.
     *
     * @param other enemy instance to copy
     */
    public Enemy(Enemy other) {
    }

    /**
     * Returns the enemy archetype.
     *
     * @return enemy type
     */
    public String getType() {
        return "";
    }

    /**
     * Returns the enemy level.
     *
     * @return enemy level
     */
    public int getLevel() {
        return 0;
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
     * Returns attack stat.
     *
     * @return attack power
     */
    public int getAttack() {
        return 0;
    }

    /**
     * Returns defense stat.
     *
     * @return defense rating
     */
    public int getDefense() {
        return 0;
    }

    /**
     * Returns the equipped weapon name.
     *
     * @return weapon name
     */
    public String getWeaponName() {
        return "";
    }

    /**
     * Applies positive damage to {@code hp}, clamping at 0. Non-positive amounts are ignored.
     *
     * @param amount damage to subtract
     */
    public void takeDamage(int amount) {
    }

    /**
     * Returns a formatted summary:
     * {@code "Lv.<level> <type> [<weaponName>] HP:<hp>/<maxHp> ATK:<attack> DEF:<defense>"}.
     *
     * @return formatted enemy summary
     */
    @Override
    public String toString() {
        return "";
    }

    // =========================================================================
    // ENEMY FACTORY BENCH — Run `java Enemy` to test!
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("   ENEMY FACTORY BENCH (Lesson 5.2)                       ");
        System.out.println("==========================================================");

        System.out.println("\n[Part 1] Primary Constructor & Level Scaling:");
        System.out.println("  Goblin Lv.1   -> " + new Enemy("Goblin", 1, "Shortbow"));
        System.out.println("  Goblin Lv.5   -> " + new Enemy("Goblin", 5, "Shortbow"));
        System.out.println("  Skeleton Lv.4 -> " + new Enemy("Skeleton", 4, "Bone Axe"));
        System.out.println("  Dragon Lv.3   -> " + new Enemy("Dragon", 3, "Flame Breath"));
        System.out.println("  Invalid args  -> " + new Enemy("", -2, ""));

        System.out.println("\n[Part 2] Overloaded Constructors:");
        System.out.println("  (type, level) -> " + new Enemy("Skeleton", 2));
        System.out.println("  (type)        -> " + new Enemy("Dragon"));
        System.out.println("  ()            -> " + new Enemy());

        System.out.println("\n[Part 4] Copy Constructor & Independence:");
        Enemy original = new Enemy("Goblin", 5, "Club");
        original.takeDamage(7);
        Enemy clone = new Enemy(original);
        clone.takeDamage(10);
        System.out.println("  Original (took 7)  -> " + original);
        System.out.println("  Clone (took +10)   -> " + clone);
    }
}
