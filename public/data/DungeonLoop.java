/**
 * DungeonLoop.java — Two-Day Dungeon Crawler RPG Engine (Lessons 4.6a & 4.6b).
 *
 * Run the Campaign Sandbox BEFORE unlocking DungeonLoopCheck:
 *   javac Dice.java DungeonLoop.java
 *   java DungeonLoop
 */
public class DungeonLoop {

    // ---- Day 1 (4.6a): Multi-Round Combat Loops ----

    /**
     * Simulates a deterministic turn-based duel until either the hero or the monster falls.
     * Each round, the hero strikes first; only if the monster survives does it counterattack.
     *
     * @param playerHP         starting hit points of the hero
     * @param playerDmgPerHit  damage dealt by the hero each round
     * @param monsterHP        starting hit points of the monster
     * @param monsterDmgPerHit damage dealt by the monster if still alive
     * @return hero's remaining HP after combat, or 0 if defeated
     */
    public static int simulateDuelToDeath(int playerHP, int playerDmgPerHit, int monsterHP, int monsterDmgPerHit) {
        return 0;
    }

    /**
     * Runs a live dice-driven combat encounter using {@code Dice.roll(int)} until one combatant
     * falls. Each round the hero rolls a d20 (natural 20 is an auto-hit for double d8 damage;
     * natural 1 is an auto-miss; otherwise meeting or beating monster AC deals d8 damage). If
     * the monster survives, it rolls a d20 to meet or beat player AC for its damage die.
     *
     * @param playerName        hero display name
     * @param playerHP          hero starting HP
     * @param playerAC          hero Armor Class
     * @param playerAttackBonus hero attack modifier
     * @param monsterName       monster display name
     * @param monsterHP         monster starting HP
     * @param monsterAC         monster Armor Class
     * @param monsterAttackBonus monster attack modifier
     * @param monsterDamageDie  sides on monster damage die
     * @return true if the hero survived, false if defeated
     */
    public static boolean runCombat(String playerName, int playerHP, int playerAC,
                                    int playerAttackBonus, String monsterName,
                                    int monsterHP, int monsterAC,
                                    int monsterAttackBonus, int monsterDamageDie) {
        return false;
    }

    // ---- Day 2 (4.6b): Multi-Room Floors & Multi-Floor Nested Campaign ----

    /**
     * Walks a hero through a single dungeon floor one room at a time, starting at room 1.
     * In each room, the monster's HP is the base monster HP plus 2 times the room number,
     * and the battle is resolved with {@code simulateDuelToDeath}. On every third room, a
     * Healing Shrine restores 4 HP if the hero is still alive after the battle.
     *
     * @param startingHP    hero's starting HP
     * @param numRooms      total rooms on this floor
     * @param monsterBaseHP base monster HP for the floor
     * @param playerDmg     hero damage per strike
     * @param monsterDmg    monster damage per strike
     * @return remaining HP after the last room, or 0 if the hero has died
     */
    public static int exploreFloorDeterministic(int startingHP, int numRooms, int monsterBaseHP,
                                                int playerDmg, int monsterDmg) {
        return 0;
    }

    /**
     * Runs a multi-floor dungeon campaign, clearing one floor at a time and one room at a
     * time starting at floor 1, room 1. Each monster's HP is 4 times the floor number plus
     * 2 times the room number. After clearing all rooms on a floor, a campfire restores
     * 3 times the floor number in HP, never exceeding {@code maxHP}.
     *
     * @param startingHP    hero starting HP
     * @param maxHP         maximum HP cap for campfire healing
     * @param floors        number of dungeon floors
     * @param roomsPerFloor rooms per floor
     * @param playerDmg     hero damage per hit
     * @param monsterDmg    monster damage per hit
     * @return final remaining HP if all floors are cleared, or the negative floor number where the hero fell
     */
    public static int runMultiFloorCampaign(int startingHP, int maxHP, int floors, int roomsPerFloor,
                                            int playerDmg, int monsterDmg) {
        return 0;
    }

    // =========================================================================
    // DUNGEON CAMPAIGN SANDBOX — Run `java DungeonLoop` to test Day 1 & Day 2!
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("   DUNGEON CRAWLER CAMPAIGN SANDBOX (Lessons 4.6a/4.6b)   ");
        System.out.println("==========================================================");

        System.out.println("\n[Day 1 / Part 1] Deterministic Duels:");
        System.out.println("  20 HP (6 dmg) vs 12 HP (5 dmg)  -> " + simulateDuelToDeath(20, 6, 12, 5) + " HP left");
        System.out.println("  10 HP (15 dmg) vs 12 HP (99 dmg)-> " + simulateDuelToDeath(10, 15, 12, 99) + " HP left");
        System.out.println("  10 HP (3 dmg) vs 20 HP (6 dmg)  -> " + simulateDuelToDeath(10, 3, 20, 6) + " HP left");

        System.out.println("\n[Day 1 / Part 2] Live Dice Encounter (Hero vs Cave Goblin):");
        boolean won = runCombat("Aria", 24, 14, 4, "Cave Goblin", 16, 12, 2, 6);
        System.out.println("  Outcome: " + (won ? "VICTORY!" : "DEFEATED!"));

        System.out.println("\n[Day 2 / Part 3] Single-Floor Shrine Gauntlet:");
        System.out.println("  Start 20 HP, 3 rooms -> " + exploreFloorDeterministic(20, 3, 4, 5, 3) + " HP");
        System.out.println("  Start 8 HP, 3 rooms  -> " + exploreFloorDeterministic(8, 3, 4, 5, 3) + " HP");

        System.out.println("\n[Day 2 / Part 4] Multi-Floor Campaign:");
        System.out.println("  2x2 campaign (start 25/25) -> " + runMultiFloorCampaign(25, 25, 2, 2, 6, 4));
        System.out.println("  Overheal cap check (1x2)   -> " + runMultiFloorCampaign(25, 25, 1, 2, 20, 4));
        System.out.println("  Doomed run (start 10/25)   -> " + runMultiFloorCampaign(10, 25, 3, 2, 5, 4));
    }
}
