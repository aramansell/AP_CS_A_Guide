/**
 * RpgEntitiesCheck.java — acceptance test for Lesson 5.5 (Player.java & Monster.java).
 *
 * HOW TO RUN
 *   javac Dice.java Player.java Monster.java RpgEntitiesCheck.java
 *   java RpgEntitiesCheck        (runs all 4 parts)
 *   java RpgEntitiesCheck 1      (runs only Part 1; 2 through 4 run one part each)
 */
public class RpgEntitiesCheck {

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

        System.out.println("Player & Monster acceptance test (Lesson 5.5)");
        if (part > 0) {
            System.out.println("Running Part " + part + " only (run without args to test all parts)");
        }
        System.out.println("=============================================");

        if (part == 0 || part == 1) testPlayerConstructorAndGetters();
        if (part == 0 || part == 2) testPlayerHpAndToString();
        if (part == 0 || part == 3) testMonsterSpecAndStaticCount();
        if (part == 0 || part == 4) testCombatInteraction();

        System.out.println();
        System.out.println("=============================================");
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed == 0) {
            if (part == 0) {
                System.out.println("All checks passed! Your Player & Monster meet the AP spec.");
            } else {
                System.out.println("Part " + part + " passed! Run without arguments to test every part.");
            }
        } else {
            System.out.println("Fix the FAIL lines above, recompile, and run again.");
        }
    }

    private static void testPlayerConstructorAndGetters() {
        section("Part 1: Player constructor, boundaries & accessors");

        Player hero = new Player("Hero", 25, 14, 12, 16, 10);
        check("constructor stores name, HP/maxHP, and all four ability scores",
                "Hero".equals(hero.getName()) && hero.getHitPoints() == 25
                        && hero.getMaxHitPoints() == 25 && hero.getStrength() == 14
                        && hero.getDexterity() == 12 && hero.getIntelligence() == 16
                        && hero.getConstitution() == 10 && hero.isAlive());

        Player ghost = new Player("Ghost", 0, 10, 10, 10, 10);
        ghost.heal(1);
        check("HP=0 boundary: starts dead (0/1 maxHitPoints), then heals to 1/1",
                ghost.getMaxHitPoints() == 1 && ghost.getHitPoints() == 1 && ghost.isAlive());

        Player neg = new Player("", -15, 8, 9, 10, 11);
        check("blank name defaults to \"Hero\" and negative starting HP clamps to 0 (dead)",
                "Hero".equals(neg.getName()) && neg.getHitPoints() == 0
                        && neg.getMaxHitPoints() == 1 && !neg.isAlive());

        check("all Player fields are private", Player.class.getFields().length == 0);
    }

    private static void testPlayerHpAndToString() {
        section("Part 2: Player setHP, takeDamage, heal & toString()");

        Player hero = new Player("Hero", 25, 14, 12, 16, 10);
        hero.takeDamage(8);
        hero.takeDamage(-5);
        check("takeDamage(8) drops HP to 17 (negative damage ignored)",
                hero.getHitPoints() == 17 && hero.isAlive());

        hero.takeDamage(100);
        check("overkill takeDamage(100) clamps HP to 0 and sets isAlive() false",
                hero.getHitPoints() == 0 && !hero.isAlive());

        hero.heal(15);
        hero.heal(-4);
        hero.heal(500);
        check("heal(15) -> 15; overheal heal(500) clamps to maxHitPoints (25)",
                hero.getHitPoints() == 25 && hero.isAlive());

        hero.setHP(-20);
        boolean lowClamp = hero.getHitPoints() == 0;
        hero.setHP(999);
        boolean highClamp = hero.getHitPoints() == 25;
        check("setHP clamps both below 0 and above maxHitPoints, and toString() matches format",
                lowClamp && highClamp
                        && "Hero \u2014 HP: 25/25, STR:14 DEX:12 INT:16 CON:10".equals(hero.toString()));
    }

    private static void testMonsterSpecAndStaticCount() {
        section("Part 3: Monster constructors, attack(), static defeatedCount & toString()");

        Monster g = new Monster("Goblin", 10, 12, 6);
        Monster invalid = new Monster("", 0, 2, 1);
        check("4-arg constructor defaults isBoss=false and validates hp>0(10), ac>=6(10), die>=2(6)",
                "Goblin".equals(g.getName()) && !g.isBoss() && g.getHitPoints() == 10
                        && g.getArmorClass() == 12 && g.getDamageDie() == 6
                        && "Monster".equals(invalid.getName()) && invalid.getHitPoints() == 10
                        && invalid.getArmorClass() == 10 && invalid.getDamageDie() == 6);

        Monster dragon = new Monster("Dragon", 80, 18, 12, true);
        Monster invalidBoss = new Monster("Imp", -5, 1, 0, true);
        check("5-arg boss constructor chains validation and sets isBoss=true",
                dragon.isBoss() && dragon.getHitPoints() == 80 && dragon.getArmorClass() == 18
                        && invalidBoss.isBoss() && invalidBoss.getHitPoints() == 10
                        && invalidBoss.getArmorClass() == 10 && invalidBoss.getDamageDie() == 6);

        check("all Monster fields (instance and static) are private",
                Monster.class.getFields().length == 0);

        boolean normalInRange = true;
        for (int i = 0; i < 100; i++) {
            int r = g.attack();
            if (r < 1 || r > 6) normalInRange = false;
        }
        boolean bossInRange = true;
        long bossSum = 0;
        for (int i = 0; i < 400; i++) {
            int r = dragon.attack();
            if (r < 1 || r > 12) bossInRange = false;
            bossSum += r;
        }
        double bossAvg = bossSum / 400.0;
        check("attack() stays in [1, die] and boss advantage average on d12 exceeds 7.0 (got "
                + String.format("%.2f", bossAvg) + ")",
                normalInRange && bossInRange && bossAvg > 7.0);

        check("toString() exact format for normal (2 spaces) and boss (\u2606 prefix)",
                "  Goblin \u2014 HP:10/10 AC:12 d6".equals(g.toString())
                        && "\u2606 Dragon \u2014 HP:80/80 AC:18 d12".equals(dragon.toString()));

        int before = Monster.getDefeatedCount();
        g.takeDamage(10);
        int afterFirstKill = Monster.getDefeatedCount();
        g.takeDamage(50);
        int afterOverkill = Monster.getDefeatedCount();
        check("DOUBLE-COUNT GUARD: defeatedCount increments once on death, NOT again on overkill",
                afterFirstKill == before + 1 && afterOverkill == before + 1 && !g.isAlive());
    }

    private static void testCombatInteraction() {
        section("Part 4: Player <-> Monster combat interaction");

        int before = Monster.getDefeatedCount();
        Player hero = new Player("Aria", 30, 15, 12, 10, 12);
        Monster orc = new Monster("Orc", 15, 12, 6);

        boolean firstHit = hero.attackTarget(orc, 6);
        boolean lethalHit = hero.attackTarget(orc, 12);
        check("attackTarget damages monster (false while alive) and returns true on lethal blow",
                !firstHit && lethalHit && !orc.isAlive()
                        && Monster.getDefeatedCount() == before + 1);

        boolean repeatHit = hero.attackTarget(orc, 10);
        Player fallen = new Player("Fallen", 0, 10, 10, 10, 10);
        Monster fresh = new Monster("Slime", 10, 10, 4);
        boolean deadAttacker = fallen.attackTarget(fresh, 5);
        boolean nullTarget = hero.attackTarget(null, 5);
        check("attackTarget guards dead attackers, dead targets, and null targets",
                !repeatHit && !deadAttacker && !nullTarget
                        && fresh.getHitPoints() == 10 && Monster.getDefeatedCount() == before + 1);

        int dmg = fresh.retaliate(hero);
        check("retaliate(hero) rolls monster damage [1, 4] and applies it to hero",
                dmg >= 1 && dmg <= 4 && hero.getHitPoints() == 30 - dmg);

        int deadRetaliate = orc.retaliate(hero);
        int hpBefore = hero.getHitPoints();
        int vsDeadHero = fresh.retaliate(fallen);
        check("DEAD MONSTER GUARD: defeated monster retaliates for 0; hitting dead hero deals 0",
                deadRetaliate == 0 && hero.getHitPoints() == hpBefore && vsDeadHero == 0);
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
