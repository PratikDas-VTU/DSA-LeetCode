# [509. Fibonacci Number](https://leetcode.com/problems/fibonacci-number/)

**Difficulty:** Easy  
**Acceptance Rate:** 74.9%  
**Topics:** `Math` · `Dynamic Programming` · `Recursion` · `Memoization`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 0 ms (Beats 100.00%) | 41.6 MB (Beats 50.24%) | 31/31 | 2026-12-04 | [View](https://leetcode.com/submissions/detail/2209528184/) |

---

The **Fibonacci numbers**, commonly denoted `F(n)` form a sequence, called the **Fibonacci sequence**, such that each number is the sum of the two preceding ones, starting from `0` and `1`. That is,

```text
F(0) = 0, F(1) = 1
F(n) = F(n - 1) + F(n - 2), for n > 1.
```

Given `n`, calculate `F(n)`.

**Example 1:**

```text
Input: n = 2
Output: 1
Explanation: F(2) = F(1) + F(0) = 1 + 0 = 1.
```

**Example 2:**

```text
Input: n = 3
Output: 2
Explanation: F(3) = F(2) + F(1) = 1 + 1 = 2.
```

**Example 3:**

```text
Input: n = 4
Output: 3
Explanation: F(4) = F(3) + F(2) = 2 + 1 = 3.
```

**Constraints:**

- `0 <= n <= 30`

### Similar Problems

- [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) (Easy)
- [Split Array into Fibonacci Sequence](https://leetcode.com/problems/split-array-into-fibonacci-sequence/) (Medium)
- [Length of Longest Fibonacci Subsequence](https://leetcode.com/problems/length-of-longest-fibonacci-subsequence/) (Medium)
- [N-th Tribonacci Number](https://leetcode.com/problems/n-th-tribonacci-number/) (Easy)
- [Three Fibonacci Sum](https://leetcode.com/problems/three-fibonacci-sum/) (Easy)
