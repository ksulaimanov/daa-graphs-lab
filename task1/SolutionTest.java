// Local tests. Run:  javac *.java && java SolutionTest
public class SolutionTest {
    static int passed = 0, failed = 0;

    public static void main(String[] args) {
        check("LeetCode example 1 (one big island)", new String[]{
                "11110",
                "11010",
                "11000",
                "00000"}, 1);
        check("LeetCode example 2 (three islands, diagonal touch)", new String[]{
                "11000",
                "11000",
                "00100",
                "00011"}, 3);
        check("All water", new String[]{
                "000",
                "000"}, 0);
        check("Single large island (all land)", new String[]{
                "111",
                "111",
                "111"}, 1);
        check("Single cell land", new String[]{"1"}, 1);
        check("Single cell water", new String[]{"0"}, 0);
        check("Checkerboard: diagonals are NOT connected", new String[]{
                "101",
                "010",
                "101"}, 5);
        check("One row", new String[]{"1011001"}, 3);
        check("U-shape (DFS must turn around)", new String[]{
                "101",
                "101",
                "111"}, 1);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
        if (failed > 0) System.exit(1);
    }

    static void check(String name, String[] rows, int expected) {
        char[][] grid = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) grid[i] = rows[i].toCharArray();
        int got = new Solution().numIslands(grid);
        boolean ok = got == expected;
        if (ok) passed++; else failed++;
        System.out.printf("%s %-50s expected=%d got=%d%n", ok ? "[PASS]" : "[FAIL]", name, expected, got);
    }
}
