class Solution {
    public int percentageLetter(String s, char letter) {
       int[] f = new int[26];
        for(char ch : s.toCharArray())
        {
            f[ch - 'a']++;
        }   
        return (f[letter - 'a'] * 100 / s.length());
    }
}