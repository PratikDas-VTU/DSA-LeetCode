# [278. First Bad Version](https://leetcode.com/problems/first-bad-version/)

**Difficulty:** Easy  
**Acceptance Rate:** 48.5%  
**Topics:** `Binary Search` · `Interactive`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 13 ms (Beats 99.88%) | 41.6 MB (Beats 52.66%) | 24/24 | 2027-01-01 | [View](https://leetcode.com/submissions/detail/2229549084/) |

---

You are a product manager and currently leading a team to develop a new product. Unfortunately, the latest version of your product fails the quality check. Since each version is developed based on the previous version, all the versions after a bad version are also bad.

Suppose you have `n` versions `[1, 2, ..., n]` and you want to find out the first bad one, which causes all the following ones to be bad.

You are given an API `bool isBadVersion(version)` which returns whether `version` is bad. Implement a function to find the first bad version. You should minimize the number of calls to the API.

**Example 1:**

```text
Input: n = 5, bad = 4
Output: 4
Explanation:
call isBadVersion(3) -> false
call isBadVersion(5) -> true
call isBadVersion(4) -> true
Then 4 is the first bad version.
```

**Example 2:**

```text
Input: n = 1, bad = 1
Output: 1
```

**Constraints:**

- `1 <= bad <= n <= 2^31 - 1`

### Similar Problems

- [Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) (Medium)
- [Search Insert Position](https://leetcode.com/problems/search-insert-position/) (Easy)
- [Guess Number Higher or Lower](https://leetcode.com/problems/guess-number-higher-or-lower/) (Easy)
