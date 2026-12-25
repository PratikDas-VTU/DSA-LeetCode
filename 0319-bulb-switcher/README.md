# [319. Bulb Switcher](https://leetcode.com/problems/bulb-switcher/)

**Difficulty:** Medium  
**Acceptance Rate:** 59.2%  
**Topics:** `Math` · `Brainteaser`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 0 ms (Beats 100.00%) | 41.6 MB (Beats 30.03%) | 35/35 | 2026-12-25 | [View](https://leetcode.com/submissions/detail/2224683320/) |

---

There are `n` bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.

On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the `i^th` round, you toggle every `i` bulb. For the `n^th` round, you only toggle the last bulb.

Return *the number of bulbs that are on after `n` rounds*.

**Example 1:**

![Problem diagram](https://assets.leetcode.com/uploads/2020/11/05/bulb.jpg)

```text
Input: n = 3
Output: 1
Explanation: At first, the three bulbs are [off, off, off].
After the first round, the three bulbs are [on, on, on].
After the second round, the three bulbs are [on, off, on].
After the third round, the three bulbs are [on, off, off].
So you should return 1 because there is only one bulb is on.
```

**Example 2:**

```text
Input: n = 0
Output: 0
```

**Example 3:**

```text
Input: n = 1
Output: 1
```

**Constraints:**

- `0 <= n <= 10^9`

### Similar Problems

- [Bulb Switcher II](https://leetcode.com/problems/bulb-switcher-ii/) (Medium)
- [Minimum Number of K Consecutive Bit Flips](https://leetcode.com/problems/minimum-number-of-k-consecutive-bit-flips/) (Hard)
- [Number of Times Binary String Is Prefix-Aligned](https://leetcode.com/problems/number-of-times-binary-string-is-prefix-aligned/) (Medium)
- [Find the Pivot Integer](https://leetcode.com/problems/find-the-pivot-integer/) (Easy)
