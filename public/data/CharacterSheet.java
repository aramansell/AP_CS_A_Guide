/**
 * CharacterSheet.java — RPG Hero Blueprint, Class Stats & Leveling (Lesson 5.1).
 *
 * Run the built-in Character Sheet Bench BEFORE unlocking CharacterSheetCheck:
 *   javac CharacterSheet.java
 *   java CharacterSheet
 */
public class CharacterSheet {

    // TODO (Part 1): Declare private instance variables for name, characterClass,
    // level, hp, maxHp, mp, maxMp, strength, dexterity, and intelligence.

    /**
     * Constructs a level-1 {@code CharacterSheet} with starting stats determined by
     * {@code characterClass}. If {@code name} or {@code characterClass} is null or empty,
     * defaults that field to {@code "Adventurer"}. Sets {@code level} to 1 and initializes
     * {@code maxHp} and {@code maxMp} to match starting {@code hp} and {@code mp}.
     *
     * @param name           hero name
     * @param characterClass class name ("Fighter", "Wizard", "Rogue", or another title)
     */
    public CharacterSheet(String name, String characterClass) {
    }

    /**
     * Returns the character's name.
     *
     * @return character name
     */
    public String getName() {
        return "";
    }

    /**
     * Returns the character's class name.
     *
     * @return character class
     */
    public String getCharacterClass() {
        return "";
    }

    /**
     * Returns the character's current level.
     *
     * @return current level
     */
    public int getLevel() {
        return 0;
    }

    /**
     * Returns the character's current HP.
     *
     * @return current hit points
     */
    public int getHp() {
        return 0;
    }

    /**
     * Returns the character's maximum HP.
     *
     * @return maximum hit points
     */
    public int getMaxHp() {
        return 0;
    }

    /**
     * Returns the character's current MP.
     *
     * @return current mana points
     */
    public int getMp() {
        return 0;
    }

    /**
     * Returns the character's maximum MP.
     *
     * @return maximum mana points
     */
    public int getMaxMp() {
        return 0;
    }

    /**
     * Returns the character's Strength stat.
     *
     * @return strength score
     */
    public int getStrength() {
        return 0;
    }

    /**
     * Returns the character's Dexterity stat.
     *
     * @return dexterity score
     */
    public int getDexterity() {
        return 0;
    }

    /**
     * Returns the character's Intelligence stat.
     *
     * @return intelligence score
     */
    public int getIntelligence() {
        return 0;
    }

    /**
     * Computes the D&amp;D-style Strength modifier using integer division:
     * {@code (strength - 10) / 2}.
     *
     * @return strength modifier
     */
    public int getStrengthModifier() {
        return 0;
    }

    /**
     * Computes the character's overall power rating as
     * {@code strength + dexterity + intelligence + level * 5}.
     *
     * @return total power rating
     */
    public int getPowerRating() {
        return 0;
    }

    /**
     * Advances the character by one level: increments {@code level} by 1, increases
     * {@code maxHp} by 5 and {@code maxMp} by 3, and restores {@code hp} and {@code mp}
     * to their new maximums.
     */
    public void levelUp() {
    }

    /**
     * Returns a single-line summary formatted as
     * {@code "<name> (Lv.<level> <characterClass>) HP:<hp>/<maxHp> MP:<mp>/<maxMp>"}.
     *
     * @return formatted character sheet summary
     */
    @Override
    public String toString() {
        return "";
    }

    // =========================================================================
    // CHARACTER SHEET BENCH — Run `java CharacterSheet` to test!
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("   CHARACTER SHEET BENCH (Lesson 5.1)                     ");
        System.out.println("==========================================================");

        CharacterSheet fighter = new CharacterSheet("Aria", "Fighter");
        CharacterSheet wizard = new CharacterSheet("Lyra", "Wizard");
        CharacterSheet rogue = new CharacterSheet("Kael", "Rogue");
        CharacterSheet fallback = new CharacterSheet("", "");

        System.out.println("\n[Parts 1 & 2] Starting Heroes:");
        System.out.println("  Fighter  -> " + fighter + " | STR:" + fighter.getStrength()
                + " DEX:" + fighter.getDexterity() + " INT:" + fighter.getIntelligence());
        System.out.println("  Wizard   -> " + wizard + " | STR:" + wizard.getStrength()
                + " DEX:" + wizard.getDexterity() + " INT:" + wizard.getIntelligence());
        System.out.println("  Rogue    -> " + rogue + " | STR:" + rogue.getStrength()
                + " DEX:" + rogue.getDexterity() + " INT:" + rogue.getIntelligence());
        System.out.println("  Fallback -> " + fallback);

        System.out.println("\n[Part 3] Derived Stats:");
        System.out.println("  Aria STR mod -> " + fighter.getStrengthModifier()
                + ", power -> " + fighter.getPowerRating());
        System.out.println("  Lyra STR mod -> " + wizard.getStrengthModifier()
                + ", power -> " + wizard.getPowerRating());

        System.out.println("\n[Part 4] Level Up (Aria levels up twice; Lyra stays Lv.1):");
        fighter.levelUp();
        fighter.levelUp();
        System.out.println("  Aria -> " + fighter + " | power -> " + fighter.getPowerRating());
        System.out.println("  Lyra -> " + wizard + " (should still be Lv.1!)");
    }
}
