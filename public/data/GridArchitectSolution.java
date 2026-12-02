/**
 * GridArchitectSolution.java — instructor solution for Lesson 4.4 (Nested Loops).
 *
 * Complete reference implementation of the four methods specified in
 * GridArchitect.java. Method bodies are drop-in replacements for the stubs;
 * copy any part you want to review into a student's GridArchitect.java.
 *
 * TO VERIFY AGAINST THE ACCEPTANCE TEST
 *   Copy this file into a scratch folder as GridArchitect.java (rename the
 *   public class to GridArchitect as well), then run:
 *     javac GridArchitect.java GridArchitectCheck.java
 *     java GridArchitectCheck
 *   Expected: 13 passed, 0 failed
 *
 * TO RUN THE MAP PREVIEW
 *     javac GridArchitectSolution.java
 *     java GridArchitectSolution
 */
public class GridArchitectSolution {

    /**
     * Generates an ASCII dungeon chamber of {@code rows} by {@code cols} tiles:
     * '#' along every outer border cell, '.' on interior floor cells, and '\n'
     * at the end of every row.
     *
     * <p>Outer loop walks rows; inner loop walks columns; the newline is appended
     * after the inner loop ends so each row produces exactly one line.</p>
     *
     * @param rows number of rows (precondition: rows >= 2)
     * @param cols number of columns (precondition: cols >= 2)
     * @return multi-line ASCII map string ending with '\n'
     */
    public static String buildBorderedRoom(int rows, int cols) {
        String result = "";
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (r == 0 || r == rows - 1 || c == 0 || c == cols - 1) {
                    result += "#";
                } else {
                    result += ".";
                }
            }
            result += "\n";
        }
        return result;
    }

    /**
     * Renders a square {@code size} x {@code size} fog-of-war radar centered around
     * the hero at {@code (heroRow, heroCol)}: '@' at the hero's tile, '.' for any
     * other tile within Manhattan distance {@code <= visionRadius}, and '?' beyond.
     *
     * <p>The hero check comes first because the hero's own tile has distance 0,
     * which would otherwise be classified as visible floor.</p>
     *
     * @param size         width and height of the square map
     * @param heroRow      0-based hero row index
     * @param heroCol      0-based hero column index
     * @param visionRadius maximum Manhattan distance visible around the hero
     * @return multi-line ASCII fog-of-war grid with '\n' after every row
     */
    public static String renderFogOfWar(int size, int heroRow, int heroCol, int visionRadius) {
        String result = "";
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int dist = Math.abs(r - heroRow) + Math.abs(c - heroCol);
                if (r == heroRow && c == heroCol) {
                    result += "@";
                } else if (dist <= visionRadius) {
                    result += ".";
                } else {
                    result += "?";
                }
            }
            result += "\n";
        }
        return result;
    }

    /**
     * Generates a right-aligned stone staircase of {@code height} rows where row {@code r}
     * (1..height) has {@code height - r} '.' tiles followed by {@code r} '#' tiles and '\n'.
     * Returns "" if {@code height <= 0}.
     *
     * <p>Two sequential (not nested) inner loops: first the shrinking dots, then the
     * growing hashes. When height <= 0 the outer loop condition is immediately false,
     * so the method returns the initial empty string.</p>
     *
     * @param height number of staircase steps
     * @return multi-line staircase string, or "" when height <= 0
     */
    public static String buildRightStaircase(int height) {
        String result = "";
        for (int r = 1; r <= height; r++) {
            for (int d = 0; d < height - r; d++) {
                result += ".";
            }
            for (int h = 0; h < r; h++) {
                result += "#";
            }
            result += "\n";
        }
        return result;
    }

    /**
     * Counts distinct unordered chest-tier pairs (a, b) with {@code 1 <= a < b <= maxTier}
     * whose combined tier {@code (a + b)} is divisible by 3.
     *
     * <p>The dependent inner bound {@code b = a + 1} guarantees a < b, which rules out
     * both self-pairs like (3, 3) and reversed duplicates like (2, 1).</p>
     *
     * @param maxTier highest chest tier available
     * @return number of unique Lucky Pairs (0 if maxTier <= 1)
     */
    public static int countLuckyLootPairs(int maxTier) {
        int count = 0;
        for (int a = 1; a <= maxTier; a++) {
            for (int b = a + 1; b <= maxTier; b++) {
                if ((a + b) % 3 == 0) {
                    count++;
                }
            }
        }
        return count;
    }

    // =========================================================================
    // DUNGEON MAP RENDERER PREVIEW — Run `java GridArchitectSolution` to inspect maps!
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("   DUNGEON MAP RENDERER PREVIEW (Lesson 4.4 Solution)     ");
        System.out.println("==========================================================");

        System.out.println("\n[Part 1] Bordered Room 3x4:");
        printGrid(buildBorderedRoom(3, 4));
        System.out.println("[Part 1] Bordered Room 2x2:");
        printGrid(buildBorderedRoom(2, 2));

        System.out.println("\n[Part 2] Fog of War 5x5, hero=(2,2), radius=1:");
        printGrid(renderFogOfWar(5, 2, 2, 1));
        System.out.println("[Part 2] Fog of War 3x3, hero=(0,0), radius=2:");
        printGrid(renderFogOfWar(3, 0, 0, 2));
        System.out.println("[Part 2] Fog of War 3x3, hero=(1,1), radius=0:");
        printGrid(renderFogOfWar(3, 1, 1, 0));

        System.out.println("\n[Part 3] Right Staircase height=4:");
        printGrid(buildRightStaircase(4));
        System.out.println("[Part 3] Right Staircase height=0 length: " + buildRightStaircase(0).length());

        System.out.println("\n[Part 4] Lucky Loot Pairs:");
        System.out.println("  maxTier = 1 -> " + countLuckyLootPairs(1) + " pairs");
        System.out.println("  maxTier = 2 -> " + countLuckyLootPairs(2) + " pairs");
        System.out.println("  maxTier = 4 -> " + countLuckyLootPairs(4) + " pairs");
        System.out.println("  maxTier = 6 -> " + countLuckyLootPairs(6) + " pairs");
    }

    private static void printGrid(String grid) {
        if (grid == null || grid.isEmpty()) {
            System.out.println("  (empty output)");
        } else {
            System.out.print(grid);
            if (!grid.endsWith("\n")) {
                System.out.println("  [missing trailing newline!]");
            }
        }
    }
}
