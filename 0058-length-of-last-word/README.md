# [58. Length of Last Word](https://leetcode.com/problems/length-of-last-word/)

**Difficulty:** Easy  
**Acceptance Rate:** 60.1%  
**Topics:** `String`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 0 ms (Beats 100.00%) | 42.4 MB (Beats 72.55%) | 60/60 | 2026-12-08 | [View](https://leetcode.com/submissions/detail/2212593218/) |

---

Given a string `s` consisting of words and spaces, return *the length of the **last** word in the string.*

A **word** is a maximal substring consisting of non-space characters only.

**Example 1:**

```text
Input: s = "Hello World"
Output: 5
Explanation: The last word is "World" with length 5.
```

**Example 2:**

```text
Input: s = "   fly me   to   the moon  "
Output: 4
Explanation: The last word is "moon" with length 4.
```

**Example 3:**

```text
Input: s = "luffy is still joyboy"
Output: 6
Explanation: The last word is "joyboy" with length 6.
```

**Constraints:**

- `1 <= s.length <= 10^4`

- `s` consists of only English letters and spaces `' '`.

- There will be at least one word in `s`.
