# [4147. Sum of Subarray Extremum Ratios II](https://leetcode.com/problems/sum-of-subarray-extremum-ratios-ii/)

**Difficulty:** Hard  
**Acceptance Rate:** 23.3%  
**Topics:** _None_

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 119 ms (Beats 76.86%) | 91.1 MB (Beats 28.17%) | 979/979 | 2026-12-19 | [View](https://leetcode.com/submissions/detail/2220598838/) |

---

You are given an integer array `nums`.

For a **subarray**, let:

- `mx` be the **maximum** value of the subarray.

- `mn` be the **minimum** value of the subarray.

The **extremum ratio** of a subarray is defined as `mx / mn`, where the division is performed **exactly** without rounding. For example, `3 / 2 = 1.5` and `7 / 4 = 1.75`.

Return the sum of the **extremum ratios** of all subarrays of `nums`.

Answers with a **relative error** of at most `10^-5` will be accepted. Standard 64-bit floating-point types, such as `double` in C++ and Java, `Number` in JavaScript, and `float` in Python, provide sufficient precision to meet this tolerance.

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

- `1 <= nums.length <= 5 * 10^4`

- `1 <= nums[i] <= 5 * 10^4`

---

### Hints

<details>
<summary>Hint 1</summary>

**1a. (Monotonic stacks and segment tree)** Process the right endpoints of subarrays from left to right.

</details>

<details>
<summary>Hint 2</summary>

**1b. (Monotonic stacks and segment tree)** Use two monotonic stacks to identify the ranges of left endpoints whose minimum or maximum changes when a new element is added.

</details>

<details>
<summary>Hint 3</summary>

**1c. (Monotonic stacks and segment tree)** Maintain the sum of maximums, the sum of reciprocals of minimums, and the sum of their products in a lazy segment tree.

</details>

<details>
<summary>Hint 4</summary>

**1d. (Monotonic stacks and segment tree)** Use range assignments to update the affected minimums and maximums and obtain the contribution of every right endpoint.

</details>

<details>
<summary>Hint 5</summary>

**2a. (Divide and conquer)** Divide the array into two halves and recursively calculate the answer for each half.

</details>

<details>
<summary>Hint 6</summary>

**2b. (Divide and conquer)** For subarrays crossing the midpoint, precompute the minimum and maximum of every suffix of the left half and every prefix of the right half.

</details>

<details>
<summary>Hint 7</summary>

**2c. (Divide and conquer)** Classify crossing subarrays according to which half contains their minimum and maximum.

</details>

<details>
<summary>Hint 8</summary>

**2d. (Divide and conquer)** Exploit the monotonicity of the precomputed extrema and use prefix sums and two pointers to aggregate each case efficiently.

</details>

### Similar Problems

- [Sum of Total Strength of Wizards](https://leetcode.com/problems/sum-of-total-strength-of-wizards/) (Hard)
- [Maximum and Minimum Sums of at Most Size K Subarrays](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/) (Hard)
- [Sum of Subarray Extremum Ratios I](https://leetcode.com/problems/sum-of-subarray-extremum-ratios-i/) (Easy)
- [Sum of Subarray Extremum Ratios IV](https://leetcode.com/problems/sum-of-subarray-extremum-ratios-iv/) (Hard)
