# Longest Common Prefix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string `""`.

 

Original
Java
 **Example 1:** 

```
Input: strs = ["flower","flow","flight"]
Output: "fl"

```

 **Example 2:** 

```
Input: strs = ["dog","racecar","car"]
Output: ""
Explanation: There is no common prefix among the input strings.

```

 

 **Constraints:** 

- `1 <= strs.length <= 200`
- `0 <= strs[i].length <= 200`
- `strs[i]` consists of only lowercase English letters if it is non-empty.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 61.36%)  
**Memory:** 42.6 MB (beats 76.49%)  
**Submitted:** 2026-12-19T15:18:01.591Z  

```java
class Solution {
    public String longestCommonPrefix(String[] strs) {
        int count = 0;
        int count1 = 0;
        if (strs.length == 0) {
            return "";
        }
        String s1 = strs[0];
        int a = 0;
        int i = 1;
        while (a < s1.length()) {
            while (i < strs.length) {
                if (a < strs[i].length()) {
                    if (s1.charAt(a) == strs[i].charAt(a)) {
                        i++;
                        count++;
                    } else {
                        break;
                    }
                } else {
                    if (count1 == 0) {
                        return "";
                    } else {
                        return s1.substring(0, count1);
                    }
                }
            }
            if (count == strs.length - 1) {
                i = 1;
                count1++;
                a++;
                count = 0;
            } else {
                break;
            }
        }
        if (count1 == 0) {
            return "";
        } else {
            return s1.substring(0, count1);
        }
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/longest-common-prefix/)