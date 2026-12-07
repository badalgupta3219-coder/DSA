class Solution {
    public int minimumBuckets(String hamsters) {
        int r = 0;
        char[] ch = hamsters.toCharArray();
        for(int i = 0; i < ch.length; i++) {
            if(ch[i] != 'H') continue;
            if(i > 0 && ch[i-1] == 'D') {
                continue;
            }
            r++;
            if(i+1 < ch.length && ch[i+1] == '.') {
                ch[i+1] = 'D';
                continue;
            }
            if(i > 0 && ch[i-1] == '.') {
                continue;
            }
            return -1;
        }
        return r;
    }
}