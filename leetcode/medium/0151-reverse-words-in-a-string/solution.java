class Solution {
    public String reverseWords(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(n);
        int i = n - 1;
        int j = n - 1;
        int a=0;
        int count = 0;
        while (s.charAt(a) == ' ') {
            a++;
        }
        while(s.charAt(i)==' '){
            i--;
            j--;
        }while(i<=j && i>=a){
             if(s.charAt(i)==' '){
                sb.append(s.substring(i+1,j+1));
                sb.append(' ');
                while(s.charAt(i)==' '){
                    i--;
                }j=i;
             }else{
                i--;
             }
        }sb.append(s.substring(a,j+1));
        String s1=sb.toString();
        return s1;
    }

}
