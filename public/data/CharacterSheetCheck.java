/**
 * CharacterSheetCheck.java — acceptance test for Lesson 5.1 (CharacterSheet.java).
 *
 * HOW TO RUN
 *   javac CharacterSheet.java CharacterSheetCheck.java
 *   java CharacterSheetCheck        (runs all 4 parts)
 *   java CharacterSheetCheck 1      (runs only Part 1; 2 through 4 run one part each)
 */
public class CharacterSheetCheck {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        int part = 0;
        if (args.length > 0) {
            try {
                part = Integer.parseInt(args[0]);
            } catch (NumberFormatException ignored) {
                part = 0;
            }
        }
        if (part < 1 || part > 4) {
            part = 0;
        }

        System.out.println("CharacterSheet acceptance test (Lesson 5.1)");
        if (part > 0) {
            System.out.println("Running Part " + part + " only (run without args to test all parts)");
        }
        System.out.println("===========================================");

        if (part == 0 || part == 1) testConstructorAndGetters();
        if (part == 0 || part == 2) testClassStatsAndEquals();
        if (part == 0 || part == 3) testDerivedStatsAndToString();
        if (part == 0 || part == 4) testLevelUpAndIndependence();

        System.out.println();
        System.out.println("===========================================");
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed == 0) {
            if (part == 0) {
                System.out.println("All checks passed! Your CharacterSheet meets the AP spec.");
            } else {
                System.out.println("Part " + part + " passed! Run without arguments to test every part.");
            }
        } else {
            System.out.println("Fix the FAIL lines above, recompile, and run again.");
        }
    }

    private static void testConstructorAndGetters() {
        section("Part 1: Constructor defaults & accessors");

        CharacterSheet hero = new CharacterSheet("Aria", "Fighter");
        check("name and characterClass stored and readable via getters",
                "Aria".equals(hero.getName()) && "Fighter".equals(hero.getCharacterClass()));
        check("starting level is 1 and maxHp/maxMp match starting hp/mp",
                hero.getLevel() == 1 && hero.getHp() > 0 && hero.getHp() == hero.getMaxHp()
                        && hero.getMp() > 0 && hero.getMp() == hero.getMaxMp());

        CharacterSheet blank = new CharacterSheet("", "");
        CharacterSheet nulled = new CharacterSheet(null, null);
        check("null or empty name/class default to \"Adventurer\"",
                "Adventurer".equals(blank.getName()) && "Adventurer".equals(blank.getCharacterClass())
                        && "Adventurer".equals(nulled.getName())
                        && "Adventurer".equals(nulled.getCharacterClass()));

        check("all fields are private (only public accessors/methods exposed)",
                CharacterSheet.class.getFields().length == 0);
    }

    private static void testClassStatsAndEquals() {
        section("Part 2: Class-based stat initialization (.equals)");

        CharacterSheet fighter = new CharacterSheet("Aria", "Fighter");
        check("Fighter stats: STR=16, DEX=10, INT=8, HP=40/40, MP=10/10",
                fighter.getStrength() == 16 && fighter.getDexterity() == 10
                        && fighter.getIntelligence() == 8 && fighter.getHp() == 40
                        && fighter.getMaxHp() == 40 && fighter.getMp() == 10
                        && fighter.getMaxMp() == 10);

        CharacterSheet wizard = new CharacterSheet("Lyra", "Wizard");
        check("Wizard stats: STR=8, DEX=10, INT=16, HP=20/20, MP=40/40",
                wizard.getStrength() == 8 && wizard.getDexterity() == 10
                        && wizard.getIntelligence() == 16 && wizard.getHp() == 20
                        && wizard.getMaxHp() == 20 && wizard.getMp() == 40
                        && wizard.getMaxMp() == 40);

        CharacterSheet rogue = new CharacterSheet("Kael", "Rogue");
        check("Rogue stats: STR=10, DEX=16, INT=10, HP=25/25, MP=15/15",
                rogue.getStrength() == 10 && rogue.getDexterity() == 16
                        && rogue.getIntelligence() == 10 && rogue.getHp() == 25
                        && rogue.getMaxHp() == 25 && rogue.getMp() == 15
                        && rogue.getMaxMp() == 15);

        CharacterSheet custom = new CharacterSheet("Mira", "Paladin");
        check("unknown class keeps name \"Paladin\" and uses fallback stats (10/10/10, HP=25, MP=15)",
                "Paladin".equals(custom.getCharacterClass()) && custom.getStrength() == 10
                        && custom.getDexterity() == 10 && custom.getIntelligence() == 10
                        && custom.getHp() == 25 && custom.getMp() == 15);

        CharacterSheet freshStringFighter = new CharacterSheet("Bram", new String("Fighter"));
        check("EQUALS TRAP: new String(\"Fighter\") matches Fighter via .equals() (not ==)",
                freshStringFighter.getStrength() == 16 && freshStringFighter.getHp() == 40);
    }

    private static void testDerivedStatsAndToString() {
        section("Part 3: Derived stats & toString()");

        CharacterSheet fighter = new CharacterSheet("Aria", "Fighter");
        CharacterSheet wizard = new CharacterSheet("Lyra", "Wizard");

        check("getStrengthModifier(): Fighter(16) -> +3, Wizard(8) -> -1",
                fighter.getStrengthModifier() == 3 && wizard.getStrengthModifier() == -1);

        CharacterSheet oddStr = new CharacterSheet("Sven", "Rogue");
        check("getStrengthModifier(): Rogue(10) -> 0",
                oddStr.getStrengthModifier() == 0);

        check("getPowerRating(): Fighter Lv.1 = 16+10+8+5 = 39; Wizard Lv.1 = 8+10+16+5 = 39",
                fighter.getPowerRating() == 39 && wizard.getPowerRating() == 39);

        String text = fighter.toString();
        check("toString() exact format: \"Aria (Lv.1 Fighter) HP:40/40 MP:10/10\"",
                "Aria (Lv.1 Fighter) HP:40/40 MP:10/10".equals(text));
    }

    private static void testLevelUpAndIndependence() {
        section("Part 4: levelUp() & instance independence");

        CharacterSheet fighter = new CharacterSheet("Aria", "Fighter");
        CharacterSheet wizard = new CharacterSheet("Lyra", "Wizard");

        fighter.levelUp();
        check("single levelUp() increments level to 2, maxHp +5 (45), maxMp +3 (13), power +5 (44)",
                fighter.getLevel() == 2 && fighter.getMaxHp() == 45 && fighter.getHp() == 45
                        && fighter.getMaxMp() == 13 && fighter.getMp() == 13
                        && fighter.getPowerRating() == 44);

        fighter.levelUp();
        check("second levelUp() reaches Lv.3, HP:50/50, MP:16/16 and updates toString()",
                fighter.getLevel() == 3 && fighter.getHp() == 50 && fighter.getMaxHp() == 50
                        && fighter.getMp() == 16 && fighter.getMaxMp() == 16
                        && "Aria (Lv.3 Fighter) HP:50/50 MP:16/16".equals(fighter.toString()));

        check("INSTANCE INDEPENDENCE: leveling Aria leaves Lyra at Lv.1 (20/20 HP, 40/40 MP)",
                wizard.getLevel() == 1 && wizard.getHp() == 20 && wizard.getMaxHp() == 20
                        && wizard.getMp() == 40 && wizard.getMaxMp() == 40);
    }

    private static void section(String name) {
        System.out.println();
        System.out.println(name);
    }

    private static void check(String label, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("  PASS  " + label);
        } else {
            failed++;
            System.out.println("  FAIL  " + label);
        }
    }
}
