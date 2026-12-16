/**
 * AdventurerCheck.java — acceptance test for Lesson 5.3 (Adventurer.java).
 *
 * HOW TO RUN
 *   javac Adventurer.java AdventurerCheck.java
 *   java AdventurerCheck        (runs all 4 parts)
 *   java AdventurerCheck 1      (runs only Part 1; 2 through 4 run one part each)
 */
public class AdventurerCheck {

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

        System.out.println("Adventurer acceptance test (Lesson 5.3)");
        if (part > 0) {
            System.out.println("Running Part " + part + " only (run without args to test all parts)");
        }
        System.out.println("=======================================");

        if (part == 0 || part == 1) testConstructorAndEncapsulation();
        if (part == 0 || part == 2) testBackpackGuardrails();
        if (part == 0 || part == 3) testGoldGuardrails();
        if (part == 0 || part == 4) testHpInvariantsAndToString();

        System.out.println();
        System.out.println("=======================================");
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed == 0) {
            if (part == 0) {
                System.out.println("All checks passed! Your Adventurer meets the AP spec.");
            } else {
                System.out.println("Part " + part + " passed! Run without arguments to test every part.");
            }
        } else {
            System.out.println("Fix the FAIL lines above, recompile, and run again.");
        }
    }

    private static void testConstructorAndEncapsulation() {
        section("Part 1: Constructor guardrails & encapsulation");

        Adventurer hero = new Adventurer("Rowan", 30, 20);
        check("constructor initializes name, full HP, 0 gold, 0 weight, maxWeight, alive=true",
                "Rowan".equals(hero.getName()) && hero.getHp() == 30 && hero.getMaxHp() == 30
                        && hero.getGold() == 0 && hero.getCurrentWeight() == 0
                        && hero.getMaxWeight() == 20 && hero.isAlive());

        Adventurer clamped = new Adventurer("", -10, -5);
        Adventurer nulled = new Adventurer(null, 0, -1);
        check("invalid inputs clamp/default: name->\"Hero\", maxHp>=1, maxWeight>=0",
                "Hero".equals(clamped.getName()) && clamped.getMaxHp() == 1
                        && clamped.getHp() == 1 && clamped.getMaxWeight() == 0
                        && "Hero".equals(nulled.getName()) && nulled.getMaxHp() == 1
                        && nulled.getMaxWeight() == 0);

        check("all fields are private (no public instance fields)",
                Adventurer.class.getFields().length == 0);

        boolean hasPublicSetHp = false;
        for (java.lang.reflect.Method m : Adventurer.class.getMethods()) {
            if (m.getName().equals("setHp") || m.getName().equals("setHP")) {
                hasPublicSetHp = true;
            }
        }
        check("NO RAW setHp() SETTER: HP can only change via takeDamage/heal guardrails",
                !hasPublicSetHp);
    }

    private static void testBackpackGuardrails() {
        section("Part 2: Backpack weight guardrails");

        Adventurer hero = new Adventurer("Rowan", 30, 20);
        check("addItem(12) succeeds and brings currentWeight to 12",
                hero.addItem(12) && hero.getCurrentWeight() == 12);

        check("OVER-CAPACITY REJECT: addItem(9) returns false and leaves weight at 12",
                !hero.addItem(9) && hero.getCurrentWeight() == 12);

        check("EXACT BOUNDARY & NON-POSITIVE: addItem(8) hits 20/20; addItem(0) and addItem(-3) return false",
                hero.addItem(8) && hero.getCurrentWeight() == 20
                        && !hero.addItem(0) && !hero.addItem(-3) && hero.getCurrentWeight() == 20);

        check("dropItem: dropItem(5) -> 15; dropItem(20) rejected; dropItem(-1) rejected; dropItem(15) -> 0",
                hero.dropItem(5) && hero.getCurrentWeight() == 15
                        && !hero.dropItem(20) && hero.getCurrentWeight() == 15
                        && !hero.dropItem(-1) && !hero.dropItem(0)
                        && hero.dropItem(15) && hero.getCurrentWeight() == 0);
    }

    private static void testGoldGuardrails() {
        section("Part 3: Gold economy guardrails");

        Adventurer hero = new Adventurer("Rowan", 30, 20);
        check("addGold(50) succeeds and sets gold to 50",
                hero.addGold(50) && hero.getGold() == 50);

        check("NEGATIVE GOLD GUARD: addGold(-25) and addGold(0) return false without altering gold",
                !hero.addGold(-25) && !hero.addGold(0) && hero.getGold() == 50);

        check("spendGold(30) succeeds and leaves 20 gold; exact spendGold(20) leaves 0",
                hero.spendGold(30) && hero.getGold() == 20
                        && hero.spendGold(20) && hero.getGold() == 0);

        hero.addGold(15);
        check("OVERDRAFT & NEGATIVE SPEND GUARD: spendGold(16) and spendGold(-5) return false (gold stays 15)",
                !hero.spendGold(16) && !hero.spendGold(-5) && !hero.spendGold(0)
                        && hero.getGold() == 15);
    }

    private static void testHpInvariantsAndToString() {
        section("Part 4: Combat HP invariants & toString()");

        Adventurer hero = new Adventurer("Rowan", 25, 20);
        hero.addGold(40);
        hero.addItem(7);

        hero.takeDamage(10);
        hero.takeDamage(-5);
        check("takeDamage(10) drops HP to 15; negative damage (-5) is ignored",
                hero.getHp() == 15 && hero.isAlive());

        hero.heal(50);
        hero.heal(-10);
        check("OVERHEAL CLAMP: heal(50) clamps at maxHp (25); negative heal is ignored",
                hero.getHp() == 25);

        check("toString() exact format: \"Rowan [HP:25/25 | Gold:40 | Pack:7/20]\"",
                "Rowan [HP:25/25 | Gold:40 | Pack:7/20]".equals(hero.toString()));

        hero.takeDamage(999);
        check("OVERKILL CLAMP: takeDamage(999) clamps HP to 0 and sets isAlive() to false",
                hero.getHp() == 0 && !hero.isAlive());

        hero.heal(10);
        check("DEAD HEAL GUARD: heal(10) on a dead adventurer leaves HP at 0 and isAlive() false",
                hero.getHp() == 0 && !hero.isAlive());

        check("toString() updates dynamically after combat: \"Rowan [HP:0/25 | Gold:40 | Pack:7/20]\"",
                "Rowan [HP:0/25 | Gold:40 | Pack:7/20]".equals(hero.toString()));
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
