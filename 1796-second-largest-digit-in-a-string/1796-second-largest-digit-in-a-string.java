class Solution {
    public int secondHighest(String s) {
         int firstMax = -(int)1e5 , secondMax = -(int)1e5;
        for(char ch : s.toCharArray()){
            if(ch >= '0' && ch <= '9'){
                if(ch - '0' > firstMax){
                    secondMax = firstMax;
                    firstMax = ch - '0';
                }
                else if(ch - '0' > secondMax && ch - '0' < firstMax){
                    secondMax = ch - '0';
                }
            }
        }
        return secondMax == -(int)1e5 ? -1 : secondMax;
    }
}