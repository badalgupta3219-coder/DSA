class Solution {
    public int takeCharacters(String s, int k) {
        int n = s.length();
        if(k == 0) return 0;
        int[]f = new int[1000000];
        for(char c : s.toCharArray())
        {
            f[c - 'a']++;
        }
        if(f[0] < k || f[1] < k || f[2] < k)return -1;
        int j = 0;
        int ans = n;
        for(int i = 0; i < n; i++)
        {
            while(j < n && f[s.charAt(j)- 'a'] > k)
            {
                f[s.charAt(j) - 'a']--;
                j++;
            }
            ans = Math.min(ans, n - (j - i));
            f[s.charAt(i) - 'a']++;
        }
        return ans;
    }
}