import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

// LeetCode 207. Course Schedule
// Approach: BFS with in-degrees (Kahn's algorithm / topological sort).
// pair [a, b] means "b must be taken before a", so the edge is b -> a.
// If we can take (remove) every course, there is no cycle -> return true.
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // 1) Build adjacency list and in-degree array
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        int[] inDegree = new int[numCourses];

        for (int[] p : prerequisites) {
            int course = p[0], pre = p[1];
            graph.get(pre).add(course); // edge pre -> course
            inDegree[course]++;         // course waits for one more prerequisite
        }

        // 2) Start with all courses that have no prerequisites
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) queue.offer(i);
        }

        // 3) "Take" courses one by one and unlock the next ones
        int taken = 0;
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            taken++;
            for (int next : graph.get(cur)) {
                inDegree[next]--;
                if (inDegree[next] == 0) queue.offer(next); // all prerequisites done
            }
        }

        // 4) Courses on a cycle never reach in-degree 0, so they are never taken
        return taken == numCourses;
    }
}
