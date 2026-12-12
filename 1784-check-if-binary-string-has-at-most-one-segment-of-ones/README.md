# [1784. Check if Binary String Has at Most One Segment of Ones](https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/)

**Difficulty:** Easy  
**Acceptance Rate:** 49.4%  
**Topics:** `String`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 0 ms (Beats 100.00%) | 41.9 MB (Beats 97.66%) | 191/191 | 2026-12-12 | [View](https://leetcode.com/submissions/detail/2215650348/) |

---

Given a binary string `s` **​​​​​without leading zeros**, return `true`​​​ *if *`s`* contains **at most one contiguous segment of ones***. Otherwise, return `false`.

**Example 1:**

```text
Input: s = "1001"
Output: false
Explanation: The string has two segments of size 1.
```

**Example 2:**

```text
Input: s = "110"
Output: true
```

**Constraints:**

- `1 <= s.length <= 100`

- `s[i]`​​​​ is either `'0'` or `'1'`.

- `s[0]` is `'1'`.

---

### Hints

<details>
<summary>Hint 1</summary>

It's guaranteed to have at least one segment

</details>

<details>
<summary>Hint 2</summary>

The string size is small so you can count all segments of ones with no that have no adjacent ones.

</details>

### Similar Problems

- [Longer Contiguous Segments of Ones than Zeros](https://leetcode.com/problems/longer-contiguous-segments-of-ones-than-zeros/) (Easy)
