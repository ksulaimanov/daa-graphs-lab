# Task 3: Course Schedule (LeetCode 207)

## 1. Problem link and summary

**Link:** https://leetcode.com/problems/course-schedule/

There are `numCourses` courses `0 … numCourses-1`. A pair `[a, b]` means "to take course `a` you must first finish course `b`". Return `true` if it is possible to finish all courses, otherwise `false`.

## 2. Graph model

- **Vertices:** courses (`V = numCourses`).
- **Edges:** directed. For a pair `[a, b]` (b is required before a) the edge is **`b → a`** ("b unlocks a"). `E = prerequisites.length`.
- **In-degree of a course** = how many prerequisites it still waits for.
- All courses can be finished **⇔ the directed graph has no cycle** (it is a DAG, so a topological order exists).

**Why a directed cycle makes completion impossible.** Suppose `1 → 2 → 3 → 1`. To take 2 you need 1 first, to take 3 you need 2 first, and to take 1 you need 3 first. So to start course 1 you must already have finished course 1. No course on the cycle can ever be the first one taken, so none of them can be taken at all.

## 3. Chosen algorithm and why it fits

**Kahn's algorithm (BFS with in-degrees).**

1. Build an adjacency list (`pre → course`) and an `inDegree` array.
2. Put every course with `inDegree == 0` (no prerequisites) in a queue.
3. Repeat: take a course from the queue (`taken++`), and for every course it unlocks do `inDegree--`; if it becomes `0`, all its prerequisites are done → add it to the queue.
4. Return `taken == numCourses`.

Why it fits: it is a direct simulation of a student taking courses, always take a course whose prerequisites are finished. If at some moment no such course exists but some courses are left, those courses wait for each other → there is a cycle.

Alternative considered: **DFS with 3 colors** (0 = unvisited, 1 = visiting / on the current path, 2 = done). A cycle is found when DFS meets a node in state 1 (a back edge). Same `O(V+E)`, but Kahn's queue is easier to trace and has no recursion depth problem.

## 4. Step-by-step trace

### Example A: possible schedule (acyclic)

`numCourses = 4`, `prerequisites = [[1,0],[2,0],[3,1],[3,2]]`

Edges: `0→1`, `0→2`, `1→3`, `2→3`

```mermaid
graph LR
    0((0)) --> 1((1))
    0 --> 2((2))
    1 --> 3((3))
    2 --> 3
```

```
        0
      ↙   ↘
     1     2
      ↘   ↙
        3
```

Initial in-degrees: `[0:0, 1:1, 2:1, 3:2]` → queue = `[0]`

| Step | Poll | taken | In-degree changes | In-degrees after `[0,1,2,3]` | Queue after |
|---|---|---|---|---|---|
| 0 | - | 0 | - | `[0, 1, 1, 2]` | `[0]` |
| 1 | 0 | 1 | 1: 1→**0** (push), 2: 1→**0** (push) | `[0, 0, 0, 2]` | `[1, 2]` |
| 2 | 1 | 2 | 3: 2→1 | `[0, 0, 0, 1]` | `[2]` |
| 3 | 2 | 3 | 3: 1→**0** (push) | `[0, 0, 0, 0]` | `[3]` |
| 4 | 3 | 4 | (no outgoing edges) | `[0, 0, 0, 0]` | `[]` |

Queue is empty, `taken = 4 = numCourses` → **true**. A valid order is `0, 1, 2, 3`. ✅

### Example B: impossible schedule (cycle)

`numCourses = 4`, `prerequisites = [[1,0],[2,1],[3,2],[1,3]]`

Edges: `0→1`, `1→2`, `2→3`, `3→1` → cycle `1 → 2 → 3 → 1`

```mermaid
graph LR
    0((0)) --> 1((1))
    1 --> 2((2))
    2 --> 3((3))
    3 --> 1
```

```
  0 → 1 → 2
      ↑   ↓
      └── 3
```

Initial in-degrees: `[0:0, 1:2, 2:1, 3:1]` → queue = `[0]`

| Step | Poll | taken | In-degree changes | In-degrees after `[0,1,2,3]` | Queue after |
|---|---|---|---|---|---|
| 0 | - | 0 | - | `[0, 2, 1, 1]` | `[0]` |
| 1 | 0 | 1 | 1: 2→1 (**not 0**, still waits for 3) | `[0, 1, 1, 1]` | `[]` |

**Cycle detected here:** the queue is empty, but `taken = 1 < 4`. Courses `1, 2, 3` all still have in-degree 1, each waits for the previous one on the cycle, so none of them can ever reach 0 → **false**. ✅

## 5. Correctness

- **If the graph has no cycle, Kahn takes every course.** Any finite DAG always has at least one vertex with in-degree 0 (otherwise, walking backwards along incoming edges we would repeat a vertex after at most V steps, which is a cycle). Removing a vertex from a DAG leaves a DAG. So among the remaining courses there is always one with in-degree 0 in the queue, until all V are taken → `taken == V` → `true`.
- **If the graph has a cycle, Kahn never takes a course on it.** For a course `x` on a cycle, its predecessor `y` on the cycle must be taken before `x`'s in-degree can become 0, and `y` needs its own predecessor first, and so on around the cycle back to `x`. So no course of the cycle is ever the first one to reach in-degree 0 → they are never taken → `taken < V` → `false`.
- A course is added to the queue only once (exactly when its in-degree drops to 0), so `taken` counts each course at most once.

## 6. Complexity (V courses, E prerequisites)

- **Time: `O(V + E)`.** Building the graph: `O(V + E)`. Each course is pushed and polled at most once: `O(V)`. Each edge is looked at exactly once, when its source course is polled: `O(E)`.
- **Auxiliary space: `O(V + E)`.** Adjacency list stores V lists with E entries total; `inDegree` array `O(V)`; queue `O(V)`.

## 7. Edge cases and tests

Run locally: `javac *.java && java SolutionTest`

| Test | Input | Expected | Why it matters |
|---|---|---|---|
| LeetCode ex. 1 | `2, [[1,0]]` | true | simple chain |
| LeetCode ex. 2 | `2, [[1,0],[0,1]]` | false | 2-node cycle |
| Example A (diamond) | `4, [[1,0],[2,0],[3,1],[3,2]]` | true | **acyclic**, node with 2 prerequisites |
| Example B | `4, [[1,0],[2,1],[3,2],[1,3]]` | false | **cyclic**, cycle not including the start course |
| No prerequisites | `3, []` | true | every course has in-degree 0 |
| Self-loop | `1, [[0,0]]` | false | course requires itself |
| Disconnected + cycle | `5, [[1,0],[3,2],[4,3],[2,4]]` | false | cycle in only one part of the graph |
| Disconnected, no cycle | `5, [[1,0],[3,2],[4,3]]` | true | several separate components |
| Duplicate edge | `2, [[1,0],[1,0]]` | true | in-degree 2 then decreased twice |

All 9 tests pass.

## 8. LeetCode evidence and video

- **Accepted submission:** ![Accepted](evidence/accepted.png)
- **Submission link:** https://leetcode.com/problems/course-schedule/submissions/2215257912/
- **Video (3-5 min, screen recording):** https://drive.google.com/file/d/1mJc0KFLafGMdTKUrtBc186Z3DKUx0JZt/view?usp=sharing
