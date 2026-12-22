# [4144. Sum of Subarray Extremum Ratios I](https://leetcode.com/problems/sum-of-subarray-extremum-ratios-i/)

**Difficulty:** Easy  
**Acceptance Rate:** 74.1%  
**Topics:** _None_

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 3 ms (Beats 99.91%) | 47.9 MB (Beats 53.93%) | 995/995 | 2026-12-19 | [View](https://leetcode.com/submissions/detail/2220557883/) |

---

You are given an integer array `nums`.

For a **subarray**, let:

- `mx` be the **maximum** value of the subarray.

- `mn` be the **minimum** value of the subarray.

The **extremum ratio** of a subarray is defined as `mx / mn`, where the division is performed **exactly** without rounding. For example, `3 / 2 = 1.5` and `7 / 4 = 1.75`.

Return the sum of the **extremum ratios** of all subarrays of `nums`.

Answers within `10^-5` of the actual answer will be accepted. Standard 64-bit floating-point types, such as `double` in C++ and Java, `Number` in JavaScript, and `float` in Python, provide sufficient precision to meet this tolerance.

**Example 1:**

**Input:** nums = [1,3,2]

**Output:** 10.50000

**Explanation:**

Subarray
Values
Maximum Value
Minimum Value
Extremum Ratio

nums[0..0]
[1]
1
1
1 / 1 = 1

nums[0..1]
[1, 3]
3
1
3 / 1 = 3

nums[0..2]
[1, 3, 2]
3
1
3 / 1 = 3

nums[1..1]
[3]
3
3
3 / 3 = 1

nums[1..2]
[3, 2]
3
2
3 / 2 = 1.5

nums[2..2]
[2]
2
2
2 / 2 = 1

The sum of the extremum ratios of all 6 subarrays is `1 + 3 + 3 + 1 + 1.5 + 1 = 10.5`.

**Example 2:**

**Input:** nums = [3,7]

**Output:** 4.33333

**Explanation:**

Subarray
Values
Maximum Value
Minimum Value
Extremum Ratio

nums[0..0]
[3]
3
3
3 / 3 = 1

nums[0..1]
[3, 7]
7
3
7 / 3 &asymp; 2.33333

nums[1..1]
[7]
7
7
7 / 7 = 1

The sum of the extremum ratios of all 3 subarrays is `1 + 7 / 3 + 1 &asymp; 4.33333`.

**Example 3:**

**Input:** nums = [6,6,6,6,6]

**Output:** 15.00000

**Explanation:**

- All 15 subarrays have a maximum value of 6 and a minimum value of 6. Thus, each subarray has an extremum ratio of `6 / 6 = 1`.

- Therefore, the sum of the extremum ratios of all subarrays is 15.

**Constraints:**

- `1 <= nums.length <= 100`

- `1 <= nums[i] <= 100`

---

### Hints

<details>
<summary>Hint 1</summary>

Enumerate every possible starting index of a subarray.

</details>

<details>
<summary>Hint 2</summary>

Extend its ending index one position at a time while maintaining the minimum and maximum values.

</details>

<details>
<summary>Hint 3</summary>

Add the floating-point ratio of the maximum to the minimum to the answer for each subarray.

</details>

### Similar Problems

- [Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/) (Medium)
- [Sum of Subarray Extremum Ratios II](https://leetcode.com/problems/sum-of-subarray-extremum-ratios-ii/) (Hard)
