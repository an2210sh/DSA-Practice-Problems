# Reverse Integer

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a signed 32-bit integer `x`, return `x` *with its digits reversed*. If reversing `x` causes the value to go outside the signed 32-bit integer range `[-231, 231 - 1]`, then return `0`.

 **Assume the environment does not allow you to store 64-bit integers (signed or unsigned).** 

 

Original
Java
 **Example 1:** 

```
Input: x = 123
Output: 321

```

 **Example 2:** 

```
Input: x = -123
Output: -321

```

 **Example 3:** 

```
Input: x = 120
Output: 21

```

 

 **Constraints:** 

- `-231 <= x <= 231 - 1`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 59.14%)  
**Memory:** 41.9 MB (beats 78.60%)  
**Submitted:** 2026-12-19T15:37:36.657Z  

```java
class Solution {
    public int reverse(int x) {
        int rev=0;
        int n=x;
        while(n != 0){
            int digit=n%10;
            if(rev > Integer.MAX_VALUE / 10 ||
               (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }
            if(rev < Integer.MIN_VALUE / 10 ||
               (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            rev=rev * 10 + digit;
            n=n/10;
        }return rev;
       
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-integer/)