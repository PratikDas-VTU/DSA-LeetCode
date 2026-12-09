# [1704. Determine if String Halves Are Alike](https://leetcode.com/problems/determine-if-string-halves-are-alike/)

**Difficulty:** Easy  
**Acceptance Rate:** 78.9%  
**Topics:** `String` · `Counting`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 3 ms (Beats 95.08%) | 42.2 MB (Beats 98.49%) | 113/113 | 2026-12-09 | [View](https://leetcode.com/submissions/detail/2213443905/) |

---

You are given a string `s` of even length. Split this string into two halves of equal lengths, and let `a` be the first half and `b` be the second half.

Two strings are **alike** if they have the same number of vowels (`'a'`, `'e'`, `'i'`, `'o'`, `'u'`, `'A'`, `'E'`, `'I'`, `'O'`, `'U'`). Notice that `s` contains uppercase and lowercase letters.

Return `true`* if *`a`* and *`b`* are **alike***. Otherwise, return `false`.

**Example 1:**

```text
Input: s = "book"
Output: true
Explanation: a = "bo" and b = "ok". a has 1 vowel and b has 1 vowel. Therefore, they are alike.
```

**Example 2:**

```text
Input: s = "textbook"
Output: false
Explanation: a = "text" and b = "book". a has 1 vowel whereas b has 2. Therefore, they are not alike.
Notice that the vowel o is counted twice.
```

**Constraints:**

- `2 <= s.length <= 1000`

- `s.length` is even.

- `s` consists of **uppercase and lowercase** letters.

---

### Hints

<details>
<summary>Hint 1</summary>

Create a function that checks if a character is a vowel, either uppercase or lowercase.

</details>
