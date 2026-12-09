# [1108. Defanging an IP Address](https://leetcode.com/problems/defanging-an-ip-address/)

**Difficulty:** Easy  
**Acceptance Rate:** 90.2%  
**Topics:** `String`

### Solution Performance

| Language | Runtime | Memory | Testcases | Solved | Submission |
| :---: | :---: | :---: | :---: | :---: | :---: |
| Java | 0 ms (Beats 100.00%) | 41.9 MB (Beats 97.12%) | 62/62 | 2026-12-09 | [View](https://leetcode.com/submissions/detail/2213423264/) |

---

Given a valid (IPv4) IP `address`, return a defanged version of that IP address.

A *defanged IP address* replaces every period `"."` with `"[.]"`.

**Example 1:**

```text
Input: address = "1.1.1.1"
Output: "1[.]1[.]1[.]1"
```
**Example 2:**

```text
Input: address = "255.100.50.0"
Output: "255[.]100[.]50[.]0"
```

**Constraints:**

- The given `address` is a valid IPv4 address.
