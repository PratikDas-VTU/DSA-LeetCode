# [1790. Check if One String Swap Can Make Strings Equal](https://leetcode.com/problems/check-if-one-string-swap-can-make-strings-equal/)

**Difficulty:** Easy  
**Acceptance Rate:** 49.6%  
**Topics:** `Hash Table` · `String` · `Counting`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 0 ms (Beats 100.00%) | 42.4 MB (Beats 67.05%) | 137/137 | 2026-12-08 | [View](https://leetcode.com/submissions/detail/2212579304/) |

---

You are given two strings `s1` and `s2` of equal length. A **string swap** is an operation where you choose two indices in a string (not necessarily different) and swap the characters at these indices.

Return `true` *if it is possible to make both strings equal by performing **at most one string swap **on **exactly one** of the strings. *Otherwise, return `false`.

**Example 1:**

```text
Input: s1 = "bank", s2 = "kanb"
Output: true
Explanation: For example, swap the first character with the last character of s2 to make "bank".
```

**Example 2:**

```text
Input: s1 = "attack", s2 = "defend"
Output: false
Explanation: It is impossible to make them equal with one string swap.
```

**Example 3:**

```text
Input: s1 = "kelb", s2 = "kelb"
Output: true
Explanation: The two strings are already equal, so no string swap operation is required.
```

**Constraints:**

- `1 <= s1.length, s2.length <= 100`

- `s1.length == s2.length`

- `s1` and `s2` consist of only lowercase English letters.

---

### Hints

<details>
<summary>Hint 1</summary>

The answer is false if the number of nonequal positions in the strings is not equal to 0 or 2.

</details>

<details>
<summary>Hint 2</summary>

Check that these positions have the same set of characters.

</details>

### Similar Problems

- [Buddy Strings](https://leetcode.com/problems/buddy-strings/) (Easy)
- [Make Number of Distinct Characters Equal](https://leetcode.com/problems/make-number-of-distinct-characters-equal/) (Medium)
- [Count Almost Equal Pairs I](https://leetcode.com/problems/count-almost-equal-pairs-i/) (Medium)
