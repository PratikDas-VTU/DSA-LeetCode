# [709. To Lower Case](https://leetcode.com/problems/to-lower-case/)

**Difficulty:** Easy  
**Acceptance Rate:** 85.3%  
**Topics:** `String`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 0 ms (Beats 100.00%) | 41.4 MB (Beats 99.87%) | 114/114 | 2026-12-09 | [View](https://leetcode.com/submissions/detail/2213440256/) |

---

Given a string `s`, return *the string after replacing every uppercase letter with the same lowercase letter*.

**Example 1:**

```text
Input: s = "Hello"
Output: "hello"
```

**Example 2:**

```text
Input: s = "here"
Output: "here"
```

**Example 3:**

```text
Input: s = "LOVELY"
Output: "lovely"
```

**Constraints:**

- `1 <= s.length <= 100`

- `s` consists of printable ASCII characters.

---

### Hints

<details>
<summary>Hint 1</summary>

Most languages support lowercase conversion for a string data type. However, that is certainly not the purpose of the problem. Think about how the implementation of the lowercase function call can be done easily.

</details>

<details>
<summary>Hint 2</summary>

**Think ASCII!**

</details>

<details>
<summary>Hint 3</summary>

Think about the different capital letters and their ASCII codes and how that relates to their lowercase counterparts. Does there seem to be any pattern there? Any mathematical relationship that we can use?

</details>

### Similar Problems

- [Capitalize the Title](https://leetcode.com/problems/capitalize-the-title/) (Easy)
