# Task 1: Number of Islands (LeetCode 200)

## 1. Problem link and summary

**Link:** https://leetcode.com/problems/number-of-islands/

We get a grid of `'1'` (land) and `'0'` (water). Land cells that touch each other **up, down, left or right** belong to the same island. We need to return how many separate islands there are.

## 2. Graph model

- **Vertices:** every land cell `(r, c)` where `grid[r][c] == '1'`.
- **Edges:** between two land cells that are neighbours horizontally or vertically: `(r±1, c)` and `(r, c±1)`.
- **One island = one connected component** of this undirected graph. So the answer is the number of connected components.

**Implicit graph (no edge list).** I never build an adjacency list. The grid itself is the graph: for any cell I can compute its 4 possible neighbours with the direction array `{{1,0},{-1,0},{0,1},{0,-1}}`, check that the neighbour is inside the grid and is `'1'`, and that is an edge. Building all edges would cost extra `O(m·n)` memory for nothing.

**Why diagonal cells are not connected.** The problem defines adjacency as horizontal/vertical only, so a diagonal pair is **not an edge**. In the code this is simply because the direction array has only 4 directions, not 8. Example: in the grid below, `(1,1)` and `(2,2)` touch only by a corner, so they are in different islands.

## 3. Chosen algorithm and why it fits

**DFS flood fill** (recursive).

1. Scan every cell from left to right, top to bottom.
2. When I find a `'1'` that is not visited yet, that is a **new island** → `islands++`.
3. Run DFS from it and mark every reachable land cell as visited (I change it to `'0'`, "sink" it).
4. Continue the scan. Cells of an already counted island are now `'0'`, so they will not start a new count.

Why it fits: counting connected components = "start a traversal from every not-yet-visited vertex and count the starts". DFS and BFS both work; DFS is the shortest code. I mark visited cells **in the grid itself**, so I don't need a separate `boolean[][] visited` (LeetCode allows changing the input; if it was not allowed, I would use a `visited` array instead, same logic).

Alternatives considered: **BFS** with a queue (same complexity, no recursion depth risk), **Union-Find** (works too, but more code and not needed here).

## 4. Step-by-step trace

Input (LeetCode example 2), 4 rows × 5 columns:

```
      c0 c1 c2 c3 c4
r0  [  1  1  0  0  0 ]
r1  [  1  1  0  0  0 ]
r2  [  0  0  1  0  0 ]
r3  [  0  0  0  1  1 ]
```

🟩 = land, 🟦 = water

| | c0 | c1 | c2 | c3 | c4 |
|---|---|---|---|---|---|
| r0 | 🟩 | 🟩 | 🟦 | 🟦 | 🟦 |
| r1 | 🟩 | 🟩 | 🟦 | 🟦 | 🟦 |
| r2 | 🟦 | 🟦 | 🟩 | 🟦 | 🟦 |
| r3 | 🟦 | 🟦 | 🟦 | 🟩 | 🟩 |

Direction order in the code: **down, up, right, left**.

### Complete traversal of island #1 (start at `(0,0)`)

| Step | Call | Action | Result |
|---|---|---|---|
| 1 | `dfs(0,0)` | land → mark visited | **visit #1** |
| 2 | ↳ down `dfs(1,0)` | land → mark | **visit #2** |
| 3 | ↳↳ down `dfs(2,0)` | water → return | |
| 4 | ↳↳ up `dfs(0,0)` | already visited → return | |
| 5 | ↳↳ right `dfs(1,1)` | land → mark | **visit #3** |
| 6 | ↳↳↳ down `dfs(2,1)` | water → return | |
| 7 | ↳↳↳ up `dfs(0,1)` | land → mark | **visit #4** |
| 8 | ↳↳↳↳ down `(1,1)` visited, up out of grid, right `(0,2)` water, left `(0,0)` visited | all return | |
| 9 | ↳↳↳ right `(1,2)` water, left `(1,0)` visited | return | |
| 10 | ↳↳ left `(1,-1)` out of grid | return | |
| 11 | ↳ up `(-1,0)` out, right `(0,1)` visited, left `(0,-1)` out | DFS finished | `islands = 1` |

Visit order after island #1 (numbers = order in which DFS marked the cell, ✔ means it is now `'0'`):

| | c0 | c1 | c2 | c3 | c4 |
|---|---|---|---|---|---|
| r0 | ✔ 1 | ✔ 4 | 🟦 | 🟦 | 🟦 |
| r1 | ✔ 2 | ✔ 3 | 🟦 | 🟦 | 🟦 |
| r2 | 🟦 | 🟦 | 🟩 | 🟦 | 🟦 |
| r3 | 🟦 | 🟦 | 🟦 | 🟩 | 🟩 |

### Rest of the scan

- Scan reaches `(0,1)`, `(1,0)`, `(1,1)` → already `'0'`, **no new count** (this is why an island is counted only once).
- `(2,2)` is `'1'` → **island #2**. Its 4 neighbours `(3,2)`, `(1,2)`, `(2,3)`, `(2,1)` are all water. The diagonal cells `(1,1)` and `(3,3)` are **never checked**. DFS ends after 1 cell.
- `(3,3)` is `'1'` → **island #3**. DFS marks `(3,3)`, then goes right to `(3,4)`.
- Scan reaches `(3,4)` → already visited, no count.

**Answer: 3.** ✅

## 5. Correctness

- **Every island is counted at least once:** the double loop looks at every cell, so the scan reaches at least one cell of each island while it is still `'1'` and starts a count there.
- **Every island is counted at most once:** DFS from a land cell visits exactly the cells reachable through 4-directional land moves, that is the whole connected component, no more (it stops at water and grid borders) and no less (it tries all 4 neighbours of every visited cell). After DFS all those cells are `'0'`, so later in the scan they cannot start another count.
- Together: the counter goes up exactly once per connected component = once per island.

## 6. Complexity (m rows, n columns)

- **Time: `O(m·n)`.** The scan looks at each cell once. Each land cell is marked once, and when it is marked we check its 4 neighbours → constant work per cell. Calls on water/visited cells return immediately and there are at most 4 of them per land cell.
- **Auxiliary space: `O(m·n)` in the worst case**, the recursion stack. If the whole grid is land (or a long snake-shaped island), DFS can go `m·n` calls deep. In the best/typical case it is much smaller. No extra `visited` array because we mark in place (`O(1)` extra besides the stack).
  - Note: for a 300×300 all-land grid the depth can be 90 000. Java passed on LeetCode, but an iterative BFS/stack would remove this risk with the same `O(m·n)` bound.

## 7. Edge cases and tests

Run locally: `javac *.java && java SolutionTest`

| Test | Grid | Expected | Why it matters |
|---|---|---|---|
| LeetCode ex. 1 | one big island with a hole | 1 | normal case |
| LeetCode ex. 2 | grid above | 3 | **multiple islands** + diagonal touch |
| All water | `000 / 000` | 0 | no DFS starts at all |
| All land 3×3 | `111 / 111 / 111` | 1 | **single large island** |
| Single cell `1` | `1` | 1 | smallest grid |
| Single cell `0` | `0` | 0 | smallest grid |
| Checkerboard | `101 / 010 / 101` | 5 | **diagonals are not connected** |
| One row | `1011001` | 3 | 1 × n grid |
| U-shape | `101 / 101 / 111` | 1 | DFS must turn around corners |

All 9 tests pass.

## 8. LeetCode evidence and video

- **Accepted submission:** ![Accepted](evidence/accepted.png)
- **Submission link:** https://leetcode.com/problems/number-of-islands/submissions/2215255806/
- **Video (3-5 min, screen recording):** https://drive.google.com/file/d/16TwKry2lp2Z3IakHmOIBS8LNnjH3_0Up/view?usp=sharing
