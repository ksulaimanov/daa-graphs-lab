import java.util.ArrayDeque;
import java.util.Queue;

// LeetCode 994. Rotting Oranges
// Approach: multi-source BFS. All initially rotten oranges are put into the
// queue first (they are all "distance 0"). Then we process the queue level by
// level; one level = one minute.
class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        int fresh = 0;

        // 1) Put ALL rotten oranges into the queue before BFS starts, count fresh ones
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 2) queue.offer(new int[]{r, c});
                else if (grid[r][c] == 1) fresh++;
            }
        }
        if (fresh == 0) return 0; // nothing to rot

        // 2) BFS level by level
        int minutes = 0;
        while (!queue.isEmpty() && fresh > 0) {
            int levelSize = queue.size();      // oranges that became rotten in the previous minute
            for (int i = 0; i < levelSize; i++) {
                int[] cell = queue.poll();
                for (int[] d : DIRS) {
                    int nr = cell[0] + d[0], nc = cell[1] + d[1];
                    if (nr >= 0 && nc >= 0 && nr < m && nc < n && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;      // mark rotten = visited
                        fresh--;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
            minutes++;                          // one full level processed = one minute passed
        }

        // 3) If some fresh orange was never reached -> impossible
        return fresh == 0 ? minutes : -1;
    }
}
