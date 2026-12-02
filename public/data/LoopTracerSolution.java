/**
 * LoopTracerSolution.java — instructor solution for Lesson 4.5 (Loop Analysis & Fenceposts).
 *
 * Complete reference implementation of the four methods specified in
 * LoopTracer.java. Method bodies are drop-in replacements for the stubs;
 * copy any part you want to review into a student's LoopTracer.java.
 *
 * TO VERIFY AGAINST THE ACCEPTANCE TEST
 *   Copy this file into a scratch folder as LoopTracer.java (rename the
 *   public class to LoopTracer as well), then run:
 *     javac LoopTracer.java LoopTracerCheck.java
 *     java LoopTracerCheck
 *   Expected: 16 passed, 0 failed
 *
 * TO RUN THE TELEMETRY PREVIEW
 *     javac LoopTracerSolution.java
 *     java LoopTracerSolution
 */
public class LoopTracerSolution {

    /**
     * Simulates and counts how many times the body of:
     *   int val = start; while (val < limit) { val += step; }
     * executes. Returns 0 if start >= limit immediately, or -1 if it would loop forever.
     *
     * <p>The start >= limit check must come first: a loop whose condition is already
     * false executes zero times even when step is 0 or negative. Otherwise a step
     * that is not positive can never move val upward to the limit.</p>
     *
     * @param start initial loop variable value
     * @param limit exclusive upper limit
     * @param step  amount added to val on each iteration
     * @return exact number of iterations, 0 if none, or -1 for infinite loop
     */
    public static int countWhileIterations(int start, int limit, int step) {
        if (start >= limit) {
            return 0;
        }
        if (step <= 0) {
            return -1;
        }
        int count = 0;
        int val = start;
        while (val < limit) {
            val += step;
            count++;
        }
        return count;
    }

    /**
     * Builds an enchanted boundary banner with {@code pillars} copies of "[" + rune + "]"
     * joined by "---" dividers (so there are {@code pillars - 1} dividers and no trailing "---").
     * Returns "" if {@code pillars <= 0}.
     *
     * <p>Fencepost pattern: emit the first pillar before the loop, then each
     * iteration emits a divider followed by another pillar. That produces exactly
     * pillars - 1 dividers and never leaves a trailing divider.</p>
     *
     * @param rune    symbol placed inside each pillar
     * @param pillars number of pillars to construct
     * @return formatted fencepost string
     */
    public static String buildRunedFence(String rune, int pillars) {
        if (pillars <= 0) {
            return "";
        }
        String result = "[" + rune + "]";
        for (int i = 1; i < pillars; i++) {
            result += "---[" + rune + "]";
        }
        return result;
    }

    /**
     * Finds the first turn number (1, 2, 3, ...) at whose end the mage's mana reaches
     * {@code targetMana}. On every turn, the mage gains {@code gainPerTurn}; every 3rd
     * turn (turn % 3 == 0), {@code drainEveryThirdTurn} is subtracted before checking target.
     * Returns 0 if already at target before Turn 1, or -1 if target can never be reached.
     *
     * <p>Termination reasoning: over any three consecutive turns the net change is
     * {@code 3 * gainPerTurn - drainEveryThirdTurn}. If that net is zero or negative,
     * each three-turn cycle starts no higher than the previous one, so the mana can
     * never peak higher than it does in the first cycle. In that case, simulate turns
     * 1-3 once; if the target was not reached by then, it never will be. If the net
     * is positive, mana grows without bound across cycles, so keep simulating.</p>
     *
     * @param startMana           initial mana before Turn 1
     * @param gainPerTurn         mana gained every turn
     * @param drainEveryThirdTurn mana drained on turns divisible by 3
     * @param targetMana          goal mana to reach at the end of a turn
     * @return winning turn number, 0 if already at target, or -1 if unreachable
     */
    public static int firstTurnReachingMana(int startMana, int gainPerTurn, int drainEveryThirdTurn, int targetMana) {
        if (startMana >= targetMana) {
            return 0;
        }

        int netPerCycle = 3 * gainPerTurn - drainEveryThirdTurn;
        int maxTurns = (netPerCycle <= 0) ? 3 : Integer.MAX_VALUE;

        int mana = startMana;
        int turn = 0;
        while (mana < targetMana && turn < maxTurns) {
            turn++;
            mana += gainPerTurn;
            if (turn % 3 == 0) {
                mana -= drainEveryThirdTurn;
            }
        }
        return (mana >= targetMana) ? turn : -1;
    }

    /**
     * Counts the total number of inner-loop executions in:
     *   for (int i = 1; i <= n; i++)
     *     for (int j = i; j <= n; j += 2)
     *       steps++;
     *
     * <p>Simulating the loops directly makes the count auditable: the inner loop
     * starts at i (dependent bound, not 1) and advances by 2, so each i contributes
     * a shrinking number of visits. When n <= 0 the outer condition is immediately
     * false and the count stays 0.</p>
     *
     * @param n upper bound of both loops (returns 0 if n <= 0)
     * @return exact number of steps executed
     */
    public static int countTriangularSteps(int n) {
        int steps = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += 2) {
                steps++;
            }
        }
        return steps;
    }

    // =========================================================================
    // DUNGEON TELEMETRY & MANA SIMULATOR — Run `java LoopTracerSolution` to verify!
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("   DUNGEON TELEMETRY & MANA SIMULATOR (Lesson 4.5 Solution)");
        System.out.println("==========================================================");

        System.out.println("\n[Part 1] While-Loop Iteration Counter:");
        System.out.println("  (0, 10, 3)   -> " + countWhileIterations(0, 10, 3) + " iterations");
        System.out.println("  (2, 10, 4)   -> " + countWhileIterations(2, 10, 4) + " iterations");
        System.out.println("  (12, 10, 0)  -> " + countWhileIterations(12, 10, 0) + " iterations");
        System.out.println("  (0, 10, -2)  -> " + countWhileIterations(0, 10, -2) + " (-1 means infinite)");

        System.out.println("\n[Part 2] Runed Fence Banners:");
        System.out.println("  (\"*\", 3)   -> \"" + buildRunedFence("*", 3) + "\"");
        System.out.println("  (\"SOL\", 1) -> \"" + buildRunedFence("SOL", 1) + "\"");
        System.out.println("  (\"*\", 0)   -> \"" + buildRunedFence("*", 0) + "\"");

        System.out.println("\n[Part 3] Mana Turn Race:");
        System.out.println("  (20, 5, 2, 15) -> turn " + firstTurnReachingMana(20, 5, 2, 15));
        System.out.println("  (0, 5, 4, 15)  -> turn " + firstTurnReachingMana(0, 5, 4, 15));
        System.out.println("  (0, 2, 6, 10)  -> turn " + firstTurnReachingMana(0, 2, 6, 10));
        System.out.println("  (6, 2, 10, 10) -> turn " + firstTurnReachingMana(6, 2, 10, 10));

        System.out.println("\n[Part 4] Triangular Step Trace:");
        System.out.println("  n = 0 -> " + countTriangularSteps(0) + " steps");
        System.out.println("  n = 1 -> " + countTriangularSteps(1) + " steps");
        System.out.println("  n = 4 -> " + countTriangularSteps(4) + " steps");
        System.out.println("  n = 5 -> " + countTriangularSteps(5) + " steps");
    }
}
