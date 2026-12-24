# [119. Pascal's Triangle II](https://leetcode.com/problems/pascals-triangle-ii/)

**Difficulty:** Easy  
**Acceptance Rate:** 68.4%  
**Topics:** `Array` · `Dynamic Programming`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 1 ms (Beats 71.66%) | 42.3 MB (Beats 16.48%) | 34/34 | 2026-12-24 | [View](https://leetcode.com/submissions/detail/2224166028/) |

---

Given an integer `rowIndex`, return the `rowIndex^th` (**0-indexed**) row of the **Pascal's triangle**.

In **Pascal's triangle**, each number is the sum of the two numbers directly above it as shown:

![Problem diagram](https://upload.wikimedia.org/wikipedia/commons/0/0d/PascalTriangleAnimated2.gif)

**Example 1:**

```text
Input: rowIndex = 3
Output: [1,3,3,1]
```
**Example 2:**

```text
Input: rowIndex = 0
Output: [1]
```
**Example 3:**

```text
Input: rowIndex = 1
Output: [1,1]
```

**Constraints:**

- `0 <= rowIndex <= 33`

**Follow up:** Could you optimize your algorithm to use only `O(rowIndex)` extra space?

### Similar Problems

- [Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/) (Easy)
- [Find Triangular Sum of an Array](https://leetcode.com/problems/find-triangular-sum-of-an-array/) (Medium)
