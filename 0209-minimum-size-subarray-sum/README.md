# [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/)

**Difficulty:** Medium  
**Acceptance Rate:** 53.5%  
**Topics:** `Array` · `Binary Search` · `Sliding Window` · `Prefix Sum`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 2 ms (Beats 29.55%) | 68.7 MB (Beats 63.71%) | 23/23 | 2026-12-27 | [View](https://leetcode.com/submissions/detail/2225858715/) |

---

Given an array of positive integers `nums` and a positive integer `target`, return *the **minimal length** of a **subarray** whose sum is greater than or equal to* `target`. If there is no such subarray, return `0` instead.

**Example 1:**

```text
Input: target = 7, nums = [2,3,1,2,4,3]
Output: 2
Explanation: The subarray [4,3] has the minimal length under the problem constraint.
```

**Example 2:**

```text
Input: target = 4, nums = [1,4,4]
Output: 1
```

**Example 3:**

```text
Input: target = 11, nums = [1,1,1,1,1,1,1,1]
Output: 0
```

**Constraints:**

- `1 <= target <= 10^9`

- `1 <= nums.length <= 10^5`

- `1 <= nums[i] <= 10^4`

**Follow up:** If you have figured out the `O(n)` solution, try coding another solution of which the time complexity is `O(n log(n))`.

### Similar Problems

- [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) (Hard)
- [Maximum Size Subarray Sum Equals k](https://leetcode.com/problems/maximum-size-subarray-sum-equals-k/) (Medium)
- [Maximum Length of Repeated Subarray](https://leetcode.com/problems/maximum-length-of-repeated-subarray/) (Medium)
- [Minimum Operations to Reduce X to Zero](https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/) (Medium)
- [K Radius Subarray Averages](https://leetcode.com/problems/k-radius-subarray-averages/) (Medium)
