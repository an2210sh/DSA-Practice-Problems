class Solution {
    public int lengthOfLastWord(String s) {
        int count=0;
        
        int i=s.length()-1;
        while(i >= 0 ){  
            if(count==0 && s.charAt(i)==' '){
                i--;
            }else if(count!=0 && s.charAt(i)==' '){
                return count;
            }else{
                count++;
                i--;
            }
            
            }return count;
    }
    }
