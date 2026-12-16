/**
 * Spell.java — Implementing an AP FRQ 2 Class From a Specification Table (Lesson 5.6).
 *
 * Run the built-in Spell Spec Bench BEFORE unlocking SpellCheck:
 *   javac Spell.java
 *   java Spell
 */
public class Spell {

    // TODO (Part 1): Declare private instance variables for name, manaCost, damage, and castCount.

    /**
     * Constructs a {@code Spell}. Defaults null or empty {@code name} to {@code "Spark"},
     * clamps negative {@code manaCost} and {@code damage} to {@code 0}, and initializes
     * {@code castCount} to {@code 0}.
     *
     * @param name     spell name
     * @param manaCost mana required to cast (0 or greater)
     * @param damage   damage dealt on cast (0 or greater)
     */
    public Spell(String name, int manaCost, int damage) {
    }

    /**
     * Returns the spell's name.
     *
     * @return spell name
     */
    public String getName() {
        return "";
    }

    /**
     * Returns the spell's mana cost.
     *
     * @return mana cost
     */
    public int getManaCost() {
        return 0;
    }

    /**
     * Returns the spell's damage value.
     *
     * @return damage
     */
    public int getDamage() {
        return 0;
    }

    /**
     * Returns how many times this spell has been successfully cast.
     *
     * @return cast count
     */
    public int getCastCount() {
        return 0;
    }

    /**
     * Reports whether the spell can be cast when {@code manaAvailable} mana remains
     * (true when {@code manaCost} is at most {@code manaAvailable}).
     *
     * @param manaAvailable caster's current mana
     * @return true if affordable
     */
    public boolean isAffordable(int manaAvailable) {
        return false;
    }

    /**
     * Unconditionally casts the spell: increments {@code castCount} and returns {@code damage}.
     *
     * @return spell damage
     */
    public int cast() {
        return 0;
    }

    /**
     * Casts the spell only if {@code isAffordable(manaAvailable)} is true: increments
     * {@code castCount} and returns {@code damage}. Otherwise leaves {@code castCount}
     * unchanged and returns {@code 0}.
     *
     * @param manaAvailable caster's current mana
     * @return damage dealt if affordable, or 0 otherwise
     */
    public int cast(int manaAvailable) {
        return 0;
    }

    /**
     * Computes floating-point damage per point of mana cost, or {@code 0.0} when
     * {@code manaCost == 0}.
     *
     * @return average damage per mana
     */
    public double averageDamagePerMana() {
        return 0.0;
    }

    /**
     * Reports whether this spell is strictly stronger than {@code other}: higher
     * {@code damage}, or equal {@code damage} with strictly lower {@code manaCost}.
     * Returns {@code false} if {@code other} is null.
     *
     * @param other spell to compare against
     * @return true if strictly stronger
     */
    public boolean isStrongerThan(Spell other) {
        return false;
    }

    /**
     * Returns {@code "<name> (cost <manaCost>, damage <damage>)"}, for example
     * {@code "Fireball (cost 30, damage 25)"}.
     *
     * @return formatted spell summary
     */
    @Override
    public String toString() {
        return "";
    }

    // =========================================================================
    // SPELL SPEC BENCH — Run `java Spell` to test!
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("   SPELL SPEC BENCH (Lesson 5.6)                          ");
        System.out.println("==========================================================");

        Spell fireball = new Spell("Fireball", 30, 25);
        Spell frostbolt = new Spell("Frostbolt", 20, 25);
        Spell cantrip = new Spell("Cantrip", 0, 5);

        System.out.println("\n[Parts 1 & 2] Spec Table Check:");
        System.out.println("  Fireball           -> " + fireball);
        System.out.println("  isAffordable(40)   -> " + fireball.isAffordable(40));
        System.out.println("  isAffordable(30)   -> " + fireball.isAffordable(30) + " (boundary!)");
        System.out.println("  isAffordable(20)   -> " + fireball.isAffordable(20));

        System.out.println("\n[Part 3] Casting & Efficiency:");
        System.out.println("  cast(20) [too low] -> dmg=" + fireball.cast(20) + ", casts=" + fireball.getCastCount());
        System.out.println("  cast(30) [exact]   -> dmg=" + fireball.cast(30) + ", casts=" + fireball.getCastCount());
        System.out.println("  cast()             -> dmg=" + fireball.cast() + ", casts=" + fireball.getCastCount());
        System.out.println("  Fireball dmg/mana  -> " + fireball.averageDamagePerMana());
        System.out.println("  Cantrip dmg/mana   -> " + cantrip.averageDamagePerMana() + " (0-cost guard!)");

        System.out.println("\n[Part 4] Spell Comparison:");
        System.out.println("  Frostbolt stronger than Fireball? -> " + frostbolt.isStrongerThan(fireball));
        System.out.println("  Fireball stronger than Frostbolt? -> " + fireball.isStrongerThan(frostbolt));
        System.out.println("  Fireball stronger than null?      -> " + fireball.isStrongerThan(null));
    }
}
