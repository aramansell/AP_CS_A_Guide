/**
 * Monster.java — Encapsulated RPG Monster Entity, Static Kill Counter & Boss Duel (Lesson 5.5, Parts 3 & 4).
 *
 * Compile and run the full Player vs. Monster Duel Bench BEFORE unlocking RpgEntitiesCheck:
 *   javac Dice.java Player.java Monster.java
 *   java Monster
 */
public class Monster {

    // TODO (Part 3): Declare private instance variables (name, hitPoints, maxHitPoints,
    // armorClass, damageDie, isBoss) and private static int defeatedCount = 0.

    /**
     * Constructs a non-boss {@code Monster}. Defaults null or empty {@code name} to
     * {@code "Monster"}, {@code hp <= 0} to 10, {@code ac < 6} to 10, and {@code damageDie < 2} to 6.
     * Sets {@code maxHitPoints} to the validated {@code hp} and {@code isBoss} to {@code false}.
     *
     * @param name      monster name
     * @param hp        starting and max hit points
     * @param ac        armor class
     * @param damageDie die size rolled on attack (e.g., 6 for d6)
     */
    public Monster(String name, int hp, int ac, int damageDie) {
    }

    /**
     * Constructs a {@code Monster} that may be marked as a boss. Chains to the 4-argument
     * constructor via {@code this(...)} without duplicating validation logic.
     *
     * @param name      monster name
     * @param hp        starting and max hit points
     * @param ac        armor class
     * @param damageDie die size rolled on attack
     * @param isBoss    true for a boss monster
     */
    public Monster(String name, int hp, int ac, int damageDie, boolean isBoss) {
    }

    /**
     * Returns the monster's name.
     *
     * @return monster name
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
     * Returns armor class.
     *
     * @return AC
     */
    public int getArmorClass() {
        return 0;
    }

    /**
     * Returns damage die size.
     *
     * @return damage die sides
     */
    public int getDamageDie() {
        return 0;
    }

    /**
     * Reports whether this monster is a boss.
     *
     * @return true if boss
     */
    public boolean isBoss() {
        return false;
    }

    /**
     * Reports whether the monster is alive ({@code hitPoints > 0}).
     *
     * @return true if alive
     */
    public boolean isAlive() {
        return false;
    }

    /**
     * Returns total monsters defeated across all {@code Monster} instances.
     *
     * @return total defeated count
     */
    public static int getDefeatedCount() {
        return 0;
    }

    /**
     * Sets {@code hitPoints} clamped to {@code [0, maxHitPoints]}. Increments
     * {@code defeatedCount} only on the transition from alive ({@code hitPoints > 0})
     * to defeated (clamped {@code newHP == 0}).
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
     * Rolls monster damage using {@code Dice.roll(damageDie)}. Normal monsters roll once;
     * boss monsters roll twice and return the higher roll.
     *
     * @return rolled attack damage
     */
    public int attack() {
        return 0;
    }

    /**
     * Strikes back against {@code hero} if this monster is alive and {@code hero} is non-null
     * and alive: rolls {@code attack()} damage and applies it via {@code hero.takeDamage(dmg)}.
     *
     * @param hero player target
     * @return damage dealt (0 if either combatant is unable to participate)
     */
    public int retaliate(Player hero) {
        return 0;
    }

    /**
     * Returns a formatted summary:
     * {@code "\u2606 <name> \u2014 HP:<hitPoints>/<maxHitPoints> AC:<armorClass> d<damageDie>"} for bosses, or
     * {@code "  <name> \u2014 HP:<hitPoints>/<maxHitPoints> AC:<armorClass> d<damageDie>"} for normal monsters.
     *
     * @return formatted monster summary
     */
    @Override
    public String toString() {
        return "";
    }

    // =========================================================================
    // PLAYER VS. MONSTER DUEL BENCH — Run `java Monster` to test Parts 3 & 4!
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("   PLAYER VS. MONSTER DUEL BENCH (Lesson 5.5)             ");
        System.out.println("==========================================================");

        Player hero = new Player("Aria", 40, 16, 12, 10, 14);
        Monster goblin = new Monster("Goblin", 10, 12, 6);
        Monster dragon = new Monster("Dragon", 45, 16, 10, true);

        System.out.println("\n[Part 3] Entities:");
        System.out.println("  Hero   -> " + hero);
        System.out.println("  Normal -> " + goblin);
        System.out.println("  Boss   -> " + dragon);

        System.out.println("\n[Part 4] Live Duel vs. Goblin:");
        boolean slain = hero.attackTarget(goblin, 12);
        System.out.println("  Hero strikes Goblin for 12! Slain=" + slain
                + " | Goblin=" + goblin + " | Defeated=" + Monster.getDefeatedCount());
        int counter = goblin.retaliate(hero);
        System.out.println("  Dead Goblin retaliates -> " + counter + " dmg (should be 0!)");

        System.out.println("\n[Part 4] Live Exchange vs. Dragon Boss:");
        int round = 1;
        while (hero.isAlive() && dragon.isAlive() && round <= 10) {
            hero.attackTarget(dragon, 12);
            int dmg = dragon.retaliate(hero);
            System.out.println("  Round " + round + ": Hero HP=" + hero.getHitPoints()
                    + " | Dragon HP=" + dragon.getHitPoints() + " (boss hit for " + dmg + ")");
            round++;
        }
        System.out.println("  Total monsters defeated -> " + Monster.getDefeatedCount());
    }
}
