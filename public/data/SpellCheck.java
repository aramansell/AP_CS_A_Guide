/**
 * SpellCheck.java — acceptance test for Lesson 5.6 (Spell.java).
 *
 * HOW TO RUN
 *   javac Spell.java SpellCheck.java
 *   java SpellCheck        (runs all 4 parts)
 *   java SpellCheck 1      (runs only Part 1; 2 through 4 run one part each)
 */
public class SpellCheck {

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

        System.out.println("Spell acceptance test (Lesson 5.6)");
        if (part > 0) {
            System.out.println("Running Part " + part + " only (run without args to test all parts)");
        }
        System.out.println("==================================");

        if (part == 0 || part == 1) testSpecConstructorAndAccessors();
        if (part == 0 || part == 2) testBoundaryAndToString();
        if (part == 0 || part == 3) testCastingAndEfficiency();
        if (part == 0 || part == 4) testIsStrongerThan();

        System.out.println();
        System.out.println("==================================");
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed == 0) {
            if (part == 0) {
                System.out.println("All checks passed! Your Spell meets the AP FRQ 2 spec.");
            } else {
                System.out.println("Part " + part + " passed! Run without arguments to test every part.");
            }
        } else {
            System.out.println("Fix the FAIL lines above, recompile, and run again.");
        }
    }

    private static void testSpecConstructorAndAccessors() {
        section("Part 1: Spec fields, constructor validation & accessors");

        Spell fb = new Spell("Fireball", 30, 25);
        check("constructor stores name, manaCost, damage and initializes castCount=0",
                "Fireball".equals(fb.getName()) && fb.getManaCost() == 30
                        && fb.getDamage() == 25 && fb.getCastCount() == 0);

        Spell bad = new Spell("", -10, -5);
        Spell nulled = new Spell(null, -1, 0);
        check("invalid inputs default/clamp: name->\"Spark\", manaCost>=0, damage>=0",
                "Spark".equals(bad.getName()) && bad.getManaCost() == 0 && bad.getDamage() == 0
                        && "Spark".equals(nulled.getName()) && nulled.getManaCost() == 0);

        Spell heal = new Spell("Heal", 10, 0);
        check("zero-damage utility spell preserves damage=0 and manaCost=10",
                "Heal".equals(heal.getName()) && heal.getManaCost() == 10 && heal.getDamage() == 0);

        check("all Spell fields are private", Spell.class.getFields().length == 0);
    }

    private static void testBoundaryAndToString() {
        section("Part 2: isAffordable boundary & exact toString() contract");

        Spell fb = new Spell("Fireball", 30, 25);
        check("isAffordable(40) -> true; isAffordable(29) -> false",
                fb.isAffordable(40) && !fb.isAffordable(29));

        check("EXACT 'AT MOST' BOUNDARY: isAffordable(30) -> true (manaCost <= manaAvailable)",
                fb.isAffordable(30));

        check("toString() exact format: \"Fireball (cost 30, damage 25)\"",
                "Fireball (cost 30, damage 25)".equals(fb.toString()));

        Spell heal = new Spell("Heal", 10, 0);
        check("toString() on zero-damage spell: \"Heal (cost 10, damage 0)\"",
                "Heal (cost 10, damage 0)".equals(heal.toString()));
    }

    private static void testCastingAndEfficiency() {
        section("Part 3: Overloaded cast() & floating-point averageDamagePerMana()");

        Spell fb = new Spell("Fireball", 30, 25);
        check("cast(29) fails cleanly: returns 0 and leaves castCount at 0",
                fb.cast(29) == 0 && fb.getCastCount() == 0);

        check("cast(30) succeeds at exact cost, and cast() increments castCount again (total=2)",
                fb.cast(30) == 25 && fb.getCastCount() == 1
                        && fb.cast() == 25 && fb.getCastCount() == 2);

        double ratio = fb.averageDamagePerMana();
        check("FLOATING-POINT DIVISION: Fireball (25 / 30) -> ~0.8333 (not integer 0!)",
                Math.abs(ratio - (25.0 / 30.0)) < 1e-6);

        Spell cantrip = new Spell("Cantrip", 0, 5);
        check("ZERO-COST GUARD: averageDamagePerMana() with manaCost=0 returns 0.0 (no ArithmeticException)",
                Math.abs(cantrip.averageDamagePerMana() - 0.0) < 1e-6);
    }

    private static void testIsStrongerThan() {
        section("Part 4: isStrongerThan(Spell other) comparison & tie-breaker");

        Spell meteor = new Spell("Meteor", 50, 40);
        Spell fireball = new Spell("Fireball", 30, 25);
        Spell frostbolt = new Spell("Frostbolt", 20, 25);
        Spell mirror = new Spell("Flame Orb", 30, 25);

        check("higher damage wins: Meteor(40) > Fireball(25), and Fireball not stronger than Meteor",
                meteor.isStrongerThan(fireball) && !fireball.isStrongerThan(meteor));

        check("DAMAGE TIE-BREAKER: equal damage (25) picks strictly lower manaCost (20 < 30)",
                frostbolt.isStrongerThan(fireball) && !fireball.isStrongerThan(frostbolt));

        check("equal damage AND equal manaCost returns false (strictly stronger)",
                !fireball.isStrongerThan(mirror) && !fireball.isStrongerThan(fireball));

        check("null guard: isStrongerThan(null) returns false without NullPointerException",
                !fireball.isStrongerThan(null));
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
