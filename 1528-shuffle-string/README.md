# [1528. Shuffle String](https://leetcode.com/problems/shuffle-string/)

**Difficulty:** Easy  
**Acceptance Rate:** 85.5%  
**Topics:** `Array` · `String`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 2 ms (Beats 21.07%) | 44.7 MB (Beats 92.92%) | 399/399 | 2026-12-09 | [View](https://leetcode.com/submissions/detail/2213427251/) |

---

You are given a string `s` and an integer array `indices` of the **same length**. The string `s` will be shuffled such that the character at the `i^th` position moves to `indices[i]` in the shuffled string.

Return *the shuffled string*.

**Example 1:**

![Problem diagram](https://assets.leetcode.com/uploads/2020/07/09/q1.jpg)

```text
Input: s = "codeleet", indices = [4,5,6,7,0,2,1,3]
Output: "leetcode"
Explanation: As shown, "codeleet" becomes "leetcode" after shuffling.
```

**Example 2:**

```text
Input: s = "abc", indices = [0,1,2]
Output: "abc"
Explanation: After shuffling, each character remains in its position.
```

**Constraints:**

- `s.length == indices.length == n`

- `1 <= n <= 100`

- `s` consists of only lowercase English letters.

- `0 <= indices[i] < n`

- All values of `indices` are **unique**.

---

### Hints

<details>
<summary>Hint 1</summary>

You can create an auxiliary string t of length n.

</details>

<details>
<summary>Hint 2</summary>

Assign t[indexes[i]] to s[i] for each i from 0 to n-1.

</details>
