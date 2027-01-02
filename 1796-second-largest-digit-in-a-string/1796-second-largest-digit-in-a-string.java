class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int sndMax = -1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int num = ch - '0';
                if(num > max){
                    sndMax = max;
                    max = num;
                } 
                else if(num > sndMax && num < max){
                    sndMax = num;
                }
                    
            }
        }
        return sndMax;
    }
}