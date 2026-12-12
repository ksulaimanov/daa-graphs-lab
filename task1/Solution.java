// LeetCode 200. Number of Islands
// Approach: DFS flood fill. Every land cell is a vertex, every pair of
// horizontally/vertically adjacent land cells is an edge. Each island is one
// connected component, so we count how many times we start a new DFS.
class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}; // down, up, right, left

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int m = grid.length, n = grid[0].length;
        int islands = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == '1') {   // unvisited land -> new component
                    islands++;
                    dfs(grid, r, c);       // mark the whole island as visited
                }
            }
        }
        return islands;
    }

    private void dfs(char[][] grid, int r, int c) {
        // out of bounds, water, or already visited -> stop
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] != '1') return;

        grid[r][c] = '0'; // mark visited ("sink" the land cell)
        for (int[] d : DIRS) {
            dfs(grid, r + d[0], c + d[1]);
        }
    }
}
