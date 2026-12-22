# [4149. Sum of Subarray Extremum Ratios III](https://leetcode.com/problems/sum-of-subarray-extremum-ratios-iii/)

**Difficulty:** Medium  
**Acceptance Rate:** 52.0%  
**Topics:** _None_

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 3 ms (Beats 99.68%) | 130 MB (Beats 93.34%) | 958/958 | 2026-12-20 | [View](https://leetcode.com/submissions/detail/2220852158/) |

---

You are given an integer array `nums`.

For a **subarray**, let:

- `mn` be the **minimum** value of the subarray.

- `mx` be the **maximum** value of the subarray.

The **extremum ratio** of a subarray is defined as `mn / mx`, where the division is **rounded down** to the nearest integer. For example, `2 / 5 = 0` and `4 / 4 = 1`.

Return the sum of the **extremum ratios** of all subarrays of `nums`.

**Example 1:**

**Input:** nums = [2,2,5]

**Output:** 4

**Explanation:**

Subarray
Values
Minimum Value
Maximum Value
Extremum Ratio

nums[0..0]
[2]
2
2
2 / 2 = 1

nums[0..1]
[2, 2]
2
2
2 / 2 = 1

nums[0..2]
[2, 2, 5]
2
5
2 / 5 = 0

nums[1..1]
[2]
2
2
2 / 2 = 1

nums[1..2]
[2, 5]
2
5
2 / 5 = 0

nums[2..2]
[5]
5
5
5 / 5 = 1

The sum of the extremum ratios of all 6 subarrays is `1 + 1 + 0 + 1 + 0 + 1 = 4`.

**Example 2:**

**Input:** nums = [4,8]

**Output:** 2

**Explanation:**

Subarray
Values
Minimum Value
Maximum Value
Extremum Ratio

nums[0..0]
[4]
4
4
4 / 4 = 1

nums[0..1]
[4, 8]
4
8
4 / 8 = 0

nums[1..1]
[8]
8
8
8 / 8 = 1

The sum of the extremum ratios of all 3 subarrays is `1 + 0 + 1 = 2`.

**Example 3:**

**Input:** nums = [1]

**Output:** 1

**Explanation:**

The only subarray is `[1]`, whose extremum ratio is `1 / 1 = 1`. Therefore, the answer is 1.

**Constraints:**

- `1 <= nums.length <= 10^5`

- `1 <= nums[i] <= 10^9`

---

### Hints

<details>
<summary>Hint 1</summary>

What are the possible values of the floor of the minimum divided by the maximum?

</details>

<details>
<summary>Hint 2</summary>

A subarray contributes to the answer only if all its elements are equal.

</details>

<details>
<summary>Hint 3</summary>

Partition the array into maximal runs of equal elements and calculate the number of subarrays within each run.

</details>

### Similar Problems

- [Count Number of Homogenous Substrings](https://leetcode.com/problems/count-number-of-homogenous-substrings/) (Medium)
- [Number of Zero-Filled Subarrays](https://leetcode.com/problems/number-of-zero-filled-subarrays/) (Medium)
