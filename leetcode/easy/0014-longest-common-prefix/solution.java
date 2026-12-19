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
