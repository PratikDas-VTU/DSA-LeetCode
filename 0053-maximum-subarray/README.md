# [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/)

**Difficulty:** Medium  
**Acceptance Rate:** 54.2%  
**Topics:** `Array` · `Divide and Conquer` · `Dynamic Programming`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 1 ms (Beats 100.00%) | 79.9 MB (Beats 6.45%) | 210/210 | 2026-12-26 | [View](https://leetcode.com/submissions/detail/2225341014/) |

---

Given an integer array `nums`, find the subarray with the largest sum, and return *its sum*.

**Example 1:**

```text
Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
Output: 6
Explanation: The subarray [4,-1,2,1] has the largest sum 6.
```

**Example 2:**

```text
Input: nums = [1]
Output: 1
Explanation: The subarray [1] has the largest sum 1.
```

**Example 3:**

```text
Input: nums = [5,4,-1,7,8]
Output: 23
Explanation: The subarray [5,4,-1,7,8] has the largest sum 23.
```

**Constraints:**

- `1 <= nums.length <= 10^5`

- `-10^4 <= nums[i] <= 10^4`

**Follow up:** If you have figured out the `O(n)` solution, try coding another solution using the **divide and conquer** approach, which is more subtle.

### Similar Problems

- [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) (Easy)
- [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) (Medium)
- [Degree of an Array](https://leetcode.com/problems/degree-of-an-array/) (Easy)
- [Longest Turbulent Subarray](https://leetcode.com/problems/longest-turbulent-subarray/) (Medium)
- [Maximum Score Of Spliced Array](https://leetcode.com/problems/maximum-score-of-spliced-array/) (Hard)
