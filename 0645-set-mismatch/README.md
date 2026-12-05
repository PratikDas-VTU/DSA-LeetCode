# [645. Set Mismatch](https://leetcode.com/problems/set-mismatch/)

**Difficulty:** Easy  
**Acceptance Rate:** 43.1%  
**Topics:** `Array` · `Hash Table` · `Bit Manipulation` · `Sorting`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 3 ms (Beats 66.81%) | 47.2 MB (Beats 49.08%) | 49/49 | 2026-12-05 | [View](https://leetcode.com/submissions/detail/2209930283/) |

---

You have a set of integers `s`, which originally contains all the numbers from `1` to `n`. Unfortunately, due to some error, one of the numbers in `s` got duplicated to another number in the set, which results in **repetition of one** number and **loss of another** number.

You are given an integer array `nums` representing the data status of this set after the error.

Find the number that occurs twice and the number that is missing and return *them in the form of an array*.

**Example 1:**

```text
Input: nums = [1,2,2,4]
Output: [2,3]
```
**Example 2:**

```text
Input: nums = [1,1]
Output: [1,2]
```

**Constraints:**

- `2 <= nums.length <= 10^4`

- `1 <= nums[i] <= 10^4`

### Similar Problems

- [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) (Medium)
