# Valid Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

 

Original
Java
 **Example 1:** 

 **Input:** s = "anagram", t = "nagaram"

 **Output:** true

 **Example 2:** 

 **Input:** s = "rat", t = "car"

 **Output:** false

 

 **Constraints:** 

- `1 <= s.length, t.length <= 5 * 104`
- `s` and `t` consist of lowercase English letters.

 

 **Follow up:** What if the inputs contain Unicode characters? How would you adapt your solution to such a case?

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 95.54%)  
**Memory:** 43.9 MB (beats 64.41%)  
**Submitted:** 2026-12-19T15:26:38.371Z  

```java
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        } int [] arr=new int[26];
        int i=0;
        while(i<s.length()){
            int n=s.charAt(i)-'a';
            arr[n]=arr[n]+1;
            i++;
        }i=0;
        while(i<s.length()){
            int n=t.charAt(i)-'a';
            if(arr[n]>0){
                arr[n]=arr[n]-1;
            }else{
                return false;
            }i++;
        }return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-anagram/)