# DAA Graph Algorithms Lab

Student: **Kutman Sulaimanov** · Language: **Java** · 3 LeetCode Medium problems

| Task | Problem | Algorithm | Complexity | Folder |
|---|---|---|---|---|
| 1 | [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | DFS flood fill (connected components) | `O(m·n)` time, `O(m·n)` space | [task1](task1/README.md) |
| 2 | [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Multi-source BFS by levels | `O(m·n)` time, `O(m·n)` space | [task2](task2/README.md) |
| 3 | [207. Course Schedule](https://leetcode.com/problems/course-schedule/) | Kahn's algorithm (BFS + in-degrees) | `O(V+E)` time, `O(V+E)` space | [task3](task3/README.md) |

## Structure

```
daa-graphs-lab/
├── task1/  Solution.java · SolutionTest.java · README.md · evidence/
├── task2/  Solution.java · SolutionTest.java · README.md · evidence/
└── task3/  Solution.java · SolutionTest.java · README.md · evidence/
```

- `Solution.java` - the exact code submitted to LeetCode.
- `SolutionTest.java` - local tests (normal cases + edge cases).
- `README.md` - graph model, algorithm, trace, correctness, complexity, tests, evidence and video link.

## How to run tests

```bash
cd task1   # or task2 / task3
javac *.java
java SolutionTest
```

## Videos

| Task | Video |
|---|---|
| 1 | [Watch](https://drive.google.com/file/d/16TwKry2lp2Z3IakHmOIBS8LNnjH3_0Up/view?usp=sharing) |
| 2 | [Watch](https://drive.google.com/file/d/1db_AUe2DOHdAOzCNmIYSZy0p_g3p79A1/view?usp=sharing) |
| 3 | [Watch](https://drive.google.com/file/d/1mJc0KFLafGMdTKUrtBc186Z3DKUx0JZt/view?usp=sharing) |

## Resources

- LeetCode problem statements (links above).
