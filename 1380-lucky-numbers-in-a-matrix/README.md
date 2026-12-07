# [1380. Lucky Numbers in a Matrix](https://leetcode.com/problems/lucky-numbers-in-a-matrix/)

**Difficulty:** Easy  
**Acceptance Rate:** 80.3%  
**Topics:** `Array` · `Matrix`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 2 ms (Beats 98.40%) | 46.6 MB (Beats 62.68%) | 106/106 | 2026-12-07 | [View](https://leetcode.com/submissions/detail/2211774719/) |

---

Given an `m x n` matrix of **distinct **numbers, return *all **lucky numbers** in the matrix in **any **order*.

A **lucky number** is an element of the matrix such that it is the minimum element in its row and maximum in its column.

**Example 1:**

```text
Input: matrix = [[3,7,8],[9,11,13],[15,16,17]]
Output: [15]
Explanation: 15 is the only lucky number since it is the minimum in its row and the maximum in its column.
```

**Example 2:**

```text
Input: matrix = [[1,10,4,2],[9,3,8,7],[15,16,17,12]]
Output: [12]
Explanation: 12 is the only lucky number since it is the minimum in its row and the maximum in its column.
```

**Example 3:**

```text
Input: matrix = [[7,8],[1,2]]
Output: [7]
Explanation: 7 is the only lucky number since it is the minimum in its row and the maximum in its column.
```

**Constraints:**

- `m == mat.length`

- `n == mat[i].length`

- `1 <= n, m <= 50`

- `1 <= matrix[i][j] <= 10^5`.

- All elements in the matrix are distinct.

---

### Hints

<details>
<summary>Hint 1</summary>

Find out and save the minimum of each row and maximum of each column in two lists.

</details>

<details>
<summary>Hint 2</summary>

Then scan through the whole matrix to identify the elements that satisfy the criteria.

</details>
