# Valid Parentheses

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine if the input string is valid.

An input string is valid if:

- Open brackets must be closed by the same type of brackets.
- Open brackets must be closed in the correct order.
- Every close bracket has a corresponding open bracket of the same type.

 

Original
C++
 **Example 1:** 

 **Input:** s = "()"

 **Output:** true

 **Example 2:** 

 **Input:** s = "()[]{}"

 **Output:** true

 **Example 3:** 

 **Input:** s = "(]"

 **Output:** false

 **Example 4:** 

 **Input:** s = "([])"

 **Output:** true

 **Example 5:** 

 **Input:** s = "([)]"

 **Output:** false

 

 **Constraints:** 

- `1 <= s.length <= 104`
- `s` consists of parentheses only `'()[]{}'`.

## Solution

**Language:** C++  
**Runtime:** 1 ms (beats 35.55%)  
**Memory:** 8.8 MB (beats 68.80%)  
**Submitted:** 2026-12-18T18:40:27.944Z  

```cpp
class Solution {
public:
    bool isValid(string s) {
        stack<char> x;
        for (char a : s) {
            if (a == '{' || a == '[' || a == '(') {
                x.push(a);
            } else {
                if (x.empty())
                    return false;
                if ((a == ')' && x.top() != '(') ||
                    (a == '}' && x.top() != '{') ||
                    (a == ']' && x.top() != '['))
                    return false;
                x.pop();
            }
        }
        return x.empty();
    }
};

```

---

[View on LeetCode](https://leetcode.com/problems/valid-parentheses/)