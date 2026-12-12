// Local tests. Run:  javac *.java && java SolutionTest
public class SolutionTest {
    static int passed = 0, failed = 0;

    public static void main(String[] args) {
        check("LeetCode example 1", new int[][]{
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}}, 4);
        check("LeetCode example 2 (unreachable fresh)", new int[][]{
                {2, 1, 1},
                {0, 1, 1},
                {1, 0, 1}}, -1);
        check("LeetCode example 3 (no fresh oranges)", new int[][]{{0, 2}}, 0);
        check("Empty grid (only zeros)", new int[][]{{0, 0}, {0, 0}}, 0);
        check("Fresh but no rotten at all", new int[][]{{1, 1}}, -1);
        check("Several initially rotten (both ends)", new int[][]{{2, 1, 1, 1, 2}}, 2);
        check("Several rotten, center reached from 4 sides", new int[][]{
                {2, 1, 2},
                {1, 1, 1},
                {2, 1, 2}}, 2);
        check("Single rotten", new int[][]{{2}}, 0);
        check("Single fresh", new int[][]{{1}}, -1);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
        if (failed > 0) System.exit(1);
    }

    static void check(String name, int[][] grid, int expected) {
        int got = new Solution().orangesRotting(grid);
        boolean ok = got == expected;
        if (ok) passed++; else failed++;
        System.out.printf("%s %-50s expected=%d got=%d%n", ok ? "[PASS]" : "[FAIL]", name, expected, got);
    }
}
