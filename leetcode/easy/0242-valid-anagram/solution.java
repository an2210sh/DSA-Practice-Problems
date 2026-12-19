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