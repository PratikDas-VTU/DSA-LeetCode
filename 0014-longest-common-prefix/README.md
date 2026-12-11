# [14. Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/)

**Difficulty:** Easy  
**Acceptance Rate:** 48.7%  
**Topics:** `Array` · `String` · `Trie`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 1 ms (Beats 61.25%) | 42.7 MB (Beats 64.31%) | 126/126 | 2026-12-11 | [View](https://leetcode.com/submissions/detail/2214996715/) |

---

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string `""`.

**Example 1:**

```text
Input: strs = ["flower","flow","flight"]
Output: "fl"
```

**Example 2:**

```text
Input: strs = ["dog","racecar","car"]
Output: ""
Explanation: There is no common prefix among the input strings.
```

**Constraints:**

- `1 <= strs.length <= 200`

- `0 <= strs[i].length <= 200`

- `strs[i]` consists of only lowercase English letters if it is non-empty.

### Similar Problems

- [Smallest Missing Integer Greater Than Sequential Prefix Sum](https://leetcode.com/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/) (Easy)
- [Find the Length of the Longest Common Prefix](https://leetcode.com/problems/find-the-length-of-the-longest-common-prefix/) (Medium)
- [Longest Common Suffix Queries](https://leetcode.com/problems/longest-common-suffix-queries/) (Hard)
- [Longest Common Prefix After at Most One Removal](https://leetcode.com/problems/longest-common-prefix-after-at-most-one-removal/) (Medium)
