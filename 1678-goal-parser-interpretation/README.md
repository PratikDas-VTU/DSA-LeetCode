# [1678. Goal Parser Interpretation](https://leetcode.com/problems/goal-parser-interpretation/)

**Difficulty:** Easy  
**Acceptance Rate:** 88.2%  
**Topics:** `String`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 1 ms (Beats 88.76%) | 42.3 MB (Beats 82.14%) | 105/105 | 2026-12-09 | [View](https://leetcode.com/submissions/detail/2213431418/) |

---

You own a **Goal Parser** that can interpret a string `command`. The `command` consists of an alphabet of `"G"`, `"()"` and/or `"(al)"` in some order. The Goal Parser will interpret `"G"` as the string `"G"`, `"()"` as the string `"o"`, and `"(al)"` as the string `"al"`. The interpreted strings are then concatenated in the original order.

Given the string `command`, return *the **Goal Parser**'s interpretation of *`command`.

**Example 1:**

```text
Input: command = "G()(al)"
Output: "Goal"
Explanation: The Goal Parser interprets the command as follows:
G -> G
() -> o
(al) -> al
The final concatenated result is "Goal".
```

**Example 2:**

```text
Input: command = "G()()()()(al)"
Output: "Gooooal"
```

**Example 3:**

```text
Input: command = "(al)G(al)()()G"
Output: "alGalooG"
```

**Constraints:**

- `1 <= command.length <= 100`

- `command` consists of `"G"`, `"()"`, and/or `"(al)"` in some order.

---

### Hints

<details>
<summary>Hint 1</summary>

You need to check at most 2 characters to determine which character comes next.

</details>
