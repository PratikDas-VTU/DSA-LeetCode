# [326. Power of Three](https://leetcode.com/problems/power-of-three/)

**Difficulty:** Easy  
**Acceptance Rate:** 51.5%  
**Topics:** `Math` · `Recursion`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 24 ms (Beats 95.43%) | 45.4 MB (Beats 76.42%) | 21040/21040 | 2026-12-17 | [View](https://leetcode.com/submissions/detail/2219398517/) |

---

Given an integer `n`, return *`true` if it is a power of three. Otherwise, return `false`*.

An integer `n` is a power of three, if there exists an integer `x` such that `n == 3^x`.

**Example 1:**

```text
Input: n = 27
Output: true
Explanation: 27 = 33
```

**Example 2:**

```text
Input: n = 0
Output: false
Explanation: There is no x where 3x = 0.
```

**Example 3:**

```text
Input: n = -1
Output: false
Explanation: There is no x where 3x = (-1).
```

**Constraints:**

- `-2^31 <= n <= 2^31 - 1`

**Follow up:** Could you solve it without loops/recursion?

### Similar Problems

- [Power of Two](https://leetcode.com/problems/power-of-two/) (Easy)
- [Power of Four](https://leetcode.com/problems/power-of-four/) (Easy)
- [Check if Number is a Sum of Powers of Three](https://leetcode.com/problems/check-if-number-is-a-sum-of-powers-of-three/) (Medium)
