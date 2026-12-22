# [4145. Count Subarrays With Exactly Two Equal Endpoints](https://leetcode.com/problems/count-subarrays-with-exactly-two-equal-endpoints/)

**Difficulty:** Medium  
**Acceptance Rate:** 62.6%  
**Topics:** _None_

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 50 ms (Beats 64.65%) | 214.2 MB (Beats 32.52%) | 951/951 | 2026-12-19 | [View](https://leetcode.com/submissions/detail/2220586865/) |

---

You are given an integer array `nums`.

A **subarray** is called **valid** if its first and last elements are **equal**, and that value occurs **exactly twice** in the subarray.

Return the number of **valid subarrays** in `nums`.

**Example 1:**

**Input:** nums = [1,2,1,2,1]

**Output:** 3

**Explanation:**

The subarrays `nums[0..2] = [1, 2, 1]`, `nums[1..3] = [2, 1, 2]`, and `nums[2..4] = [1, 2, 1]` are the valid subarrays.

**Example 2:**

**Input:** nums = [2,2,2]

**Output:** 2

**Explanation:**

The subarrays `nums[0..1] = [2, 2]` and `nums[1..2] = [2, 2]` are the valid subarrays.

**Example 3:**

**Input:** nums = [1,2,3]

**Output:** 0

**Explanation:**

There are no valid subarrays.

**Constraints:**

- `1 <= nums.length <= 10^5`

- `1 <= nums[i] <= 10^9`

---

### Hints

<details>
<summary>Hint 1</summary>

Consider two consecutive occurrences of the same value in the array.

</details>

<details>
<summary>Hint 2</summary>

How many valid subarrays does a value that appears `f` times contribute?

</details>

<details>
<summary>Hint 3</summary>

Use a hash set to count the number of distinct values in the array.

</details>

### Similar Problems

- [Find the Number of Subarrays Where Boundary Elements Are Maximum](https://leetcode.com/problems/find-the-number-of-subarrays-where-boundary-elements-are-maximum/) (Hard)
