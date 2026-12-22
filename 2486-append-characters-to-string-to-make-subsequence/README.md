# [2486. Append Characters to String to Make Subsequence](https://leetcode.com/problems/append-characters-to-string-to-make-subsequence/)

**Difficulty:** Medium  
**Acceptance Rate:** 73.2%  
**Topics:** `Two Pointers` · `String` · `Greedy`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 7 ms (Beats 70.42%) | 46.4 MB (Beats 68.97%) | 86/86 | 2026-12-22 | [View](https://leetcode.com/submissions/detail/2222750389/) |

---

You are given two strings `s` and `t` consisting of only lowercase English letters.

Return *the minimum number of characters that need to be appended to the end of *`s`* so that *`t`* becomes a **subsequence** of *`s`.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.

**Example 1:**

```text
Input: s = "coaching", t = "coding"
Output: 4
Explanation: Append the characters "ding" to the end of s so that s = "coachingding".
Now, t is a subsequence of s ("coachingding").
It can be shown that appending any 3 characters to the end of s will never make t a subsequence.
```

**Example 2:**

```text
Input: s = "abcde", t = "a"
Output: 0
Explanation: t is already a subsequence of s ("abcde").
```

**Example 3:**

```text
Input: s = "z", t = "abcde"
Output: 5
Explanation: Append the characters "abcde" to the end of s so that s = "zabcde".
Now, t is a subsequence of s ("zabcde").
It can be shown that appending any 4 characters to the end of s will never make t a subsequence.
```

**Constraints:**

- `1 <= s.length, t.length <= 10^5`

- `s` and `t` consist only of lowercase English letters.

---

### Hints

<details>
<summary>Hint 1</summary>

Find the longest prefix of t that is a subsequence of s.

</details>

<details>
<summary>Hint 2</summary>

Use two variables to keep track of your location in s and t. If the characters match, increment both variables. Otherwise, only increment the variable for s.

</details>

<details>
<summary>Hint 3</summary>

The remaining characters in t must be appended to the end of s.

</details>

### Similar Problems

- [Is Subsequence](https://leetcode.com/problems/is-subsequence/) (Easy)
- [Minimum Operations to Make a Subsequence](https://leetcode.com/problems/minimum-operations-to-make-a-subsequence/) (Hard)
