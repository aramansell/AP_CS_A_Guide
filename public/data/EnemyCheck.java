/**
 * EnemyCheck.java — acceptance test for Lesson 5.2 (Enemy.java).
 *
 * HOW TO RUN
 *   javac Enemy.java EnemyCheck.java
 *   java EnemyCheck        (runs all 4 parts)
 *   java EnemyCheck 1      (runs only Part 1; 2 through 4 run one part each)
 */
public class EnemyCheck {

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

        System.out.println("Enemy acceptance test (Lesson 5.2)");
        if (part > 0) {
            System.out.println("Running Part " + part + " only (run without args to test all parts)");
        }
        System.out.println("==================================");

        if (part == 0 || part == 1) testPrimaryAndScaling();
        if (part == 0 || part == 2) testOverloadedConstructors();
        if (part == 0 || part == 3) testAccessorsAndToString();
        if (part == 0 || part == 4) testCopyConstructorAndDamage();

        System.out.println();
        System.out.println("==================================");
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed == 0) {
            if (part == 0) {
                System.out.println("All checks passed! Your Enemy meets the AP spec.");
            } else {
                System.out.println("Part " + part + " passed! Run without arguments to test every part.");
            }
        } else {
            System.out.println("Fix the FAIL lines above, recompile, and run again.");
        }
    }

    private static void testPrimaryAndScaling() {
        section("Part 1: Primary constructor, validation & scaling");

        Enemy g1 = new Enemy("Goblin", 1, "Shortbow");
        check("SHADOWING CHECK: primary constructor stores type, level, and weaponName",
                "Goblin".equals(g1.getType()) && g1.getLevel() == 1
                        && "Shortbow".equals(g1.getWeaponName())
                        && g1.getHp() == 10 && g1.getMaxHp() == 10
                        && g1.getAttack() == 3 && g1.getDefense() == 2);

        Enemy g5 = new Enemy("Goblin", 5, "Club");
        check("Goblin Lv.5 scales by 3.0x -> HP=30/30, ATK=9, DEF=6",
                g5.getHp() == 30 && g5.getMaxHp() == 30
                        && g5.getAttack() == 9 && g5.getDefense() == 6);

        Enemy s4 = new Enemy("Skeleton", 4, "Bone Axe");
        check("Skeleton Lv.4 (mult 1.9) truncates cleanly -> HP=28, ATK=9, DEF=5",
                s4.getHp() == 28 && s4.getMaxHp() == 28
                        && s4.getAttack() == 9 && s4.getDefense() == 5);

        Enemy d3 = new Enemy(new String("Dragon"), 3, "Flame Breath");
        check("Dragon Lv.3 (mult 3.0, .equals check) -> HP=150, ATK=36, DEF=24",
                "Dragon".equals(d3.getType()) && d3.getHp() == 150
                        && d3.getAttack() == 36 && d3.getDefense() == 24);

        Enemy invalid = new Enemy("", -4, "");
        check("invalid inputs clamp/default: type->\"Goblin\", level->1, weaponName->\"Claws\"",
                "Goblin".equals(invalid.getType()) && invalid.getLevel() == 1
                        && "Claws".equals(invalid.getWeaponName()) && invalid.getHp() == 10);
    }

    private static void testOverloadedConstructors() {
        section("Part 2: Overloaded constructors & this(...) chaining");

        Enemy twoArg = new Enemy("Skeleton", 2);
        check("Enemy(type, level) equips \"Iron Blade\" and scales Skeleton Lv.2 (HP=19, ATK=6, DEF=3)",
                "Skeleton".equals(twoArg.getType()) && twoArg.getLevel() == 2
                        && "Iron Blade".equals(twoArg.getWeaponName())
                        && twoArg.getHp() == 19 && twoArg.getAttack() == 6 && twoArg.getDefense() == 3);

        Enemy oneArg = new Enemy("Dragon");
        check("Enemy(type) defaults to Lv.1 with \"Iron Blade\" (HP=50, ATK=12, DEF=8)",
                "Dragon".equals(oneArg.getType()) && oneArg.getLevel() == 1
                        && "Iron Blade".equals(oneArg.getWeaponName())
                        && oneArg.getHp() == 50 && oneArg.getAttack() == 12 && oneArg.getDefense() == 8);

        Enemy zeroArg = new Enemy();
        check("Enemy() creates Lv.1 Goblin with \"Rusty Dagger\" (HP=10, ATK=3, DEF=2)",
                "Goblin".equals(zeroArg.getType()) && zeroArg.getLevel() == 1
                        && "Rusty Dagger".equals(zeroArg.getWeaponName())
                        && zeroArg.getHp() == 10 && zeroArg.getAttack() == 3 && zeroArg.getDefense() == 2);

        Enemy custom = new Enemy("Slime");
        check("unknown type \"Slime\" keeps its name and uses Lv.1 Goblin base stats",
                "Slime".equals(custom.getType()) && custom.getLevel() == 1
                        && custom.getHp() == 10 && custom.getAttack() == 3 && custom.getDefense() == 2);
    }

    private static void testAccessorsAndToString() {
        section("Part 3: Privacy & toString() format");

        check("all fields are private", Enemy.class.getFields().length == 0);

        Enemy d1 = new Enemy("Dragon", 1, "Tail Whip");
        check("toString() exact format: \"Lv.1 Dragon [Tail Whip] HP:50/50 ATK:12 DEF:8\"",
                "Lv.1 Dragon [Tail Whip] HP:50/50 ATK:12 DEF:8".equals(d1.toString()));

        Enemy def = new Enemy();
        check("default Enemy toString(): \"Lv.1 Goblin [Rusty Dagger] HP:10/10 ATK:3 DEF:2\"",
                "Lv.1 Goblin [Rusty Dagger] HP:10/10 ATK:3 DEF:2".equals(def.toString()));
    }

    private static void testCopyConstructorAndDamage() {
        section("Part 4: Copy constructor, takeDamage & independence");

        Enemy orig = new Enemy("Goblin", 5, "Club");
        orig.takeDamage(7);
        check("takeDamage(7) reduces Lv.5 Goblin HP from 30 to 23 (maxHp stays 30)",
                orig.getHp() == 23 && orig.getMaxHp() == 30);

        Enemy copy = new Enemy(orig);
        check("copy constructor preserves current HP (23/30) and all attributes",
                copy != orig && "Goblin".equals(copy.getType()) && copy.getLevel() == 5
                        && "Club".equals(copy.getWeaponName())
                        && copy.getHp() == 23 && copy.getMaxHp() == 30
                        && copy.getAttack() == 9 && copy.getDefense() == 6);

        copy.takeDamage(999);
        check("NO ALIASING: damaging copy to 0 HP leaves original at 23/30 HP",
                copy.getHp() == 0 && orig.getHp() == 23);

        Enemy nullCopy = new Enemy((Enemy) null);
        check("copying null falls back cleanly to default Lv.1 Goblin",
                "Goblin".equals(nullCopy.getType()) && nullCopy.getLevel() == 1
                        && "Rusty Dagger".equals(nullCopy.getWeaponName()) && nullCopy.getHp() == 10);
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
