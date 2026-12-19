# [1961. Check If String Is a Prefix of Array](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/)

**Difficulty:** Easy  
**Acceptance Rate:** 59.8%  
**Topics:** `Array` · `Two Pointers` · `String`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 1 ms (Beats 99.27%) | 43.2 MB (Beats 67.24%) | 349/349 | 2026-12-19 | [View](https://leetcode.com/submissions/detail/2220686429/) |

---

Given a string `s` and an array of strings `words`, determine whether `s` is a **prefix string** of `words`.

A string `s` is a **prefix string** of `words` if `s` can be made by concatenating the first `k` strings in `words` for some **positive** `k` no larger than `words.length`.

Return `true`* if *`s`* is a **prefix string** of *`words`*, or *`false`* otherwise*.

**Example 1:**

```text
Input: s = "iloveleetcode", words = ["i","love","leetcode","apples"]
Output: true
Explanation:
s can be made by concatenating "i", "love", and "leetcode" together.
```

**Example 2:**

```text
Input: s = "iloveleetcode", words = ["apples","i","love","leetcode"]
Output: false
Explanation:
It is impossible to make s using a prefix of arr.
```

**Constraints:**

- `1 <= words.length <= 100`

- `1 <= words[i].length <= 20`

- `1 <= s.length <= 1000`

- `words[i]` and `s` consist of only lowercase English letters.

---

### Hints

<details>
<summary>Hint 1</summary>

There are only words.length prefix strings.

</details>

<details>
<summary>Hint 2</summary>

Create all of them and see if s is one of them.

</details>

### Similar Problems

- [Count Prefixes of a Given String](https://leetcode.com/problems/count-prefixes-of-a-given-string/) (Easy)
