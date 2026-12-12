# Task 2: Rotting Oranges (LeetCode 994)

## 1. Problem link and summary

**Link:** https://leetcode.com/problems/rotting-oranges/

Each cell is `0` (empty), `1` (fresh orange) or `2` (rotten orange). Every minute, each rotten orange makes its fresh neighbours (up/down/left/right) rotten. Return the **minimum number of minutes** until no fresh orange is left, or `-1` if some fresh orange can never become rotten.

## 2. Graph model

- **Vertices:** cells that contain an orange (`1` or `2`). Empty cells are not part of the graph, rot cannot pass through them.
- **Edges:** between two orange cells that are 4-directional neighbours. Undirected, unweighted (every edge = 1 minute).
- The time when a fresh orange becomes rotten = **its shortest distance (in edges) to the nearest initially rotten orange**. The answer is the **largest** of these shortest distances. If some fresh orange has no path to any rotten one, the answer is `-1`.

Like in Task 1, the graph is implicit: neighbours are computed from the grid with a direction array, no edge list is built.

## 3. Chosen algorithm and why it fits

**Multi-source BFS, processed level by level.**

1. Put **all** rotten oranges in the queue; count fresh oranges.
2. If `fresh == 0` → return `0`.
3. While the queue is not empty and there are fresh oranges: take exactly `queue.size()` cells (one level = one minute), rot their fresh neighbours, add them to the queue, `fresh--`. After the level: `minutes++`.
4. Return `minutes` if `fresh == 0`, else `-1`.

Why BFS: BFS on an unweighted graph visits vertices in order of distance from the source(s), and that is exactly how rot spreads in time. DFS would not work: it goes deep along one path and can reach a cell by a long path first, giving a wrong (bigger) time.

**Why all rotten oranges must be in the queue before BFS starts.** All of them start rotting their neighbours **at the same time, at minute 0**. Multi-source BFS is the same as adding one imaginary "super source" connected to every rotten orange: then level 0 = all rotten oranges. If we ran BFS from one rotten orange first and then from another, the first one would "steal" cells with wrong (too large) times.
Example `[2,1,1,1,2]`: correct answer is **2** (both ends rot inwards together). BFS from the left orange only would say the right side rots at minute 3–4, which is wrong.

## 4. Step-by-step trace

Input (LeetCode example 1):

```
2 1 1
1 1 0
0 1 1
```

🟤 = rotten, 🟠 = fresh, ⬜ = empty. Direction order: down, up, right, left. Queue shows `(row,col)`.

### Minute 0: start
| | c0 | c1 | c2 |
|---|---|---|---|
| r0 | 🟤 | 🟠 | 🟠 |
| r1 | 🟠 | 🟠 | ⬜ |
| r2 | ⬜ | 🟠 | 🟠 |

Queue (frontier): **[(0,0)]**, fresh = 6

### Minute 1: process (0,0)
`(0,0)`: down `(1,0)` fresh → rot; right `(0,1)` fresh → rot.

| | c0 | c1 | c2 |
|---|---|---|---|
| r0 | 🟤 | 🟤 | 🟠 |
| r1 | 🟤 | 🟠 | ⬜ |
| r2 | ⬜ | 🟠 | 🟠 |

Queue: **[(1,0), (0,1)]**, fresh = 4

### Minute 2: process (1,0), (0,1)
`(1,0)`: right `(1,1)` → rot. `(0,1)`: down `(1,1)` already rotten (skip), right `(0,2)` → rot.

| | c0 | c1 | c2 |
|---|---|---|---|
| r0 | 🟤 | 🟤 | 🟤 |
| r1 | 🟤 | 🟤 | ⬜ |
| r2 | ⬜ | 🟠 | 🟠 |

Queue: **[(1,1), (0,2)]**, fresh = 2

### Minute 3: process (1,1), (0,2)
`(1,1)`: down `(2,1)` → rot. `(0,2)`: down `(1,2)` is empty, nothing.

| | c0 | c1 | c2 |
|---|---|---|---|
| r0 | 🟤 | 🟤 | 🟤 |
| r1 | 🟤 | 🟤 | ⬜ |
| r2 | ⬜ | 🟤 | 🟠 |

Queue: **[(2,1)]**, fresh = 1

### Minute 4: process (2,1)
`(2,1)`: right `(2,2)` → rot.

| | c0 | c1 | c2 |
|---|---|---|---|
| r0 | 🟤 | 🟤 | 🟤 |
| r1 | 🟤 | 🟤 | ⬜ |
| r2 | ⬜ | 🟤 | 🟤 |

Queue: **[(2,2)]**, fresh = 0 → loop stops (condition `fresh > 0` is false).

**Answer: 4.** ✅

Summary table:

| Minute | Frontier processed | Newly rotten | fresh left |
|---|---|---|---|
| 0 | - | (0,0) initially | 6 |
| 1 | (0,0) | (1,0), (0,1) | 4 |
| 2 | (1,0), (0,1) | (1,1), (0,2) | 2 |
| 3 | (1,1), (0,2) | (2,1) | 1 |
| 4 | (2,1) | (2,2) | 0 |

**Tricky detail:** the loop condition is `while (!queue.isEmpty() && fresh > 0)`. Without `fresh > 0`, the last rotten orange `(2,2)` would be processed as one more level, finding nothing, and `minutes` would become 5 (off by one).

### Unreachable example (LeetCode example 2)
```
2 1 1
0 1 1
1 0 1
```
The orange at `(2,0)` has an empty cell above `(1,0)` and to the right `(2,1)`. It has no edges in the graph, BFS never reaches it, the queue becomes empty while `fresh = 1` → return **-1**.

## 5. Correctness

- **BFS levels = time.** Claim: all oranges added to the queue at level `k` become rotten exactly at minute `k`, and `k` is their shortest distance to the nearest initial rotten orange. Level 0 = initial rotten oranges (distance 0). An orange gets level `k+1` only when it is a fresh neighbour of a level-`k` orange and was not reached earlier, so its shortest distance is exactly `k+1`. This is the standard BFS shortest-path property, with all sources at distance 0.
- **Each orange is rotted once:** when we rot a cell we set it to `2` right away, so no other cell can add it to the queue again.
- **Minimum time:** rot can travel only one edge per minute, so an orange at distance `d` cannot become rotten before minute `d`. BFS gives exactly `d`, so the answer = largest distance = minimum time for all.
- **-1 case:** if the queue becomes empty and `fresh > 0`, these oranges are in a component with no rotten orange, they will never rot.

## 6. Complexity (m rows, n columns)

- **Time: `O(m·n)`.** The first scan is `m·n`. Each cell enters the queue at most once (we mark it as `2` when we add it), and for each polled cell we check 4 neighbours.
- **Auxiliary space: `O(m·n)`** for the queue in the worst case (e.g. a grid full of rotten oranges, all are in the queue at once). We mark in the grid, so no extra visited array.

## 7. Edge cases and tests

Run locally: `javac *.java && java SolutionTest`

| Test | Grid | Expected | Why it matters |
|---|---|---|---|
| LeetCode ex. 1 | trace above | 4 | normal case |
| LeetCode ex. 2 | unreachable `(2,0)` | -1 | **unreachable fresh orange** |
| LeetCode ex. 3 | `[[0,2]]` | 0 | **no fresh oranges** |
| Only zeros | `[[0,0],[0,0]]` | 0 | no oranges at all |
| Fresh, no rotten | `[[1,1]]` | -1 | queue empty from the start |
| Two sources in a row | `[[2,1,1,1,2]]` | 2 | **several initially rotten** |
| Four corners rotten | `2 1 2 / 1 1 1 / 2 1 2` | 2 | several sources meet in the middle |
| Single rotten | `[[2]]` | 0 | smallest grid |
| Single fresh | `[[1]]` | -1 | smallest grid |

All 9 tests pass.

## 8. LeetCode evidence and video

- **Accepted submission:** ![Accepted](evidence/accepted.png)
- **Submission link:** https://leetcode.com/problems/rotting-oranges/submissions/2215256506/
- **Video (3-5 min, screen recording):** https://drive.google.com/file/d/1db_AUe2DOHdAOzCNmIYSZy0p_g3p79A1/view?usp=sharing
