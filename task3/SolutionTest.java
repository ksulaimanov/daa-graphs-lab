// Local tests. Run:  javac *.java && java SolutionTest
public class SolutionTest {
    static int passed = 0, failed = 0;

    public static void main(String[] args) {
        check("LeetCode example 1 (0 -> 1)", 2, new int[][]{{1, 0}}, true);
        check("LeetCode example 2 (0 <-> 1 cycle)", 2, new int[][]{{1, 0}, {0, 1}}, false);
        check("Acyclic diamond 0->1,0->2,1->3,2->3", 4,
                new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}, true);
        check("Cyclic 0->1->2->3->1", 4,
                new int[][]{{1, 0}, {2, 1}, {3, 2}, {1, 3}}, false);
        check("No prerequisites", 3, new int[][]{}, true);
        check("Self-loop (course needs itself)", 1, new int[][]{{0, 0}}, false);
        check("Disconnected parts, one has a cycle", 5,
                new int[][]{{1, 0}, {3, 2}, {4, 3}, {2, 4}}, false);
        check("Disconnected parts, no cycle", 5,
                new int[][]{{1, 0}, {3, 2}, {4, 3}}, true);
        check("Duplicate edge", 2, new int[][]{{1, 0}, {1, 0}}, true);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
        if (failed > 0) System.exit(1);
    }

    static void check(String name, int n, int[][] pre, boolean expected) {
        boolean got = new Solution().canFinish(n, pre);
        boolean ok = got == expected;
        if (ok) passed++; else failed++;
        System.out.printf("%s %-45s expected=%b got=%b%n", ok ? "[PASS]" : "[FAIL]", name, expected, got);
    }
}
