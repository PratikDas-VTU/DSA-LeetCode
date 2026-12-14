# [220. Contains Duplicate III](https://leetcode.com/problems/contains-duplicate-iii/)

**Difficulty:** Hard  
**Acceptance Rate:** 25.6%  
**Topics:** `Array` · `Sliding Window` · `Sorting` · `Bucket Sort` · `Ordered Set`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 139 ms (Beats 47.47%) | 111.6 MB (Beats 61.51%) | 58/58 | 2026-12-14 | [View](https://leetcode.com/submissions/detail/2216761425/) |

---

You are given an integer array `nums` and two integers `indexDiff` and `valueDiff`.

Find a pair of indices `(i, j)` such that:

- `i != j`,

- `abs(i - j) <= indexDiff`.

- `abs(nums[i] - nums[j]) <= valueDiff`, and

Return `true`* if such pair exists or *`false`* otherwise*.

**Example 1:**

```text
Input: nums = [1,2,3,1], indexDiff = 3, valueDiff = 0
Output: true
Explanation: We can choose (i, j) = (0, 3).
We satisfy the three conditions:
i != j --> 0 != 3
abs(i - j) <= indexDiff --> abs(0 - 3) <= 3
abs(nums[i] - nums[j]) <= valueDiff --> abs(1 - 1) <= 0
```

**Example 2:**

```text
Input: nums = [1,5,9,1,5,9], indexDiff = 2, valueDiff = 3
Output: false
Explanation: After trying all the possible pairs (i, j), we cannot satisfy the three conditions, so we return false.
```

**Constraints:**

- `2 <= nums.length <= 10^5`

- `-10^9 <= nums[i] <= 10^9`

- `1 <= indexDiff <= nums.length`

- `0 <= valueDiff <= 10^9`

---

### Hints

<details>
<summary>Hint 1</summary>

Time complexity O(n logk)  - This will give an indication that sorting is involved for k elements.

</details>

<details>
<summary>Hint 2</summary>

Use already existing state to evaluate next state  -  Like, a set of k sorted numbers are only needed to be tracked. When we are processing the next number in array, then we can utilize the existing sorted state and it is not necessary to sort next overlapping set of k numbers again.

</details>

### Similar Problems

- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) (Easy)
- [Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) (Easy)
