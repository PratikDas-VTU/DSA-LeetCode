# [41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/)

**Difficulty:** Hard  
**Acceptance Rate:** 44.2%  
**Topics:** `Array` · `Hash Table`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 2 ms (Beats 71.79%) | 85 MB (Beats 64.53%) | 183/183 | 2026-12-05 | [View](https://leetcode.com/submissions/detail/2210111441/) |

---

Given an unsorted integer array `nums`. Return the *smallest positive integer* that is *not present* in `nums`.

You must implement an algorithm that runs in `O(n)` time and uses `O(1)` auxiliary space.

**Example 1:**

```text
Input: nums = [1,2,0]
Output: 3
Explanation: The numbers in the range [1,2] are all in the array.
```

**Example 2:**

```text
Input: nums = [3,4,-1,1]
Output: 2
Explanation: 1 is in the array but 2 is missing.
```

**Example 3:**

```text
Input: nums = [7,8,9,11,12]
Output: 1
Explanation: The smallest positive integer 1 is missing.
```

**Constraints:**

- `1 <= nums.length <= 10^5`

- `-2^31 <= nums[i] <= 2^31 - 1`

---

### Hints

<details>
<summary>Hint 1</summary>

Think about how you would solve the problem in non-constant space.  Can you apply that logic to the existing space?

</details>

<details>
<summary>Hint 2</summary>

We don't care about duplicates or non-positive integers

</details>

<details>
<summary>Hint 3</summary>

Remember that O(2n) = O(n)

</details>

### Similar Problems

- [Missing Number](https://leetcode.com/problems/missing-number/) (Easy)
- [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) (Medium)
- [Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/) (Easy)
- [Couples Holding Hands](https://leetcode.com/problems/couples-holding-hands/) (Hard)
- [Smallest Number in Infinite Set](https://leetcode.com/problems/smallest-number-in-infinite-set/) (Medium)
