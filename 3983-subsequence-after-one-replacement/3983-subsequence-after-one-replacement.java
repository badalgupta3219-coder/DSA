class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int[]pref = new int[n];
        int[]suff = new int[n];
        Arrays.fill(pref , -1);
        Arrays.fill(suff , -1);

        int j = 0;
        for(int i = 0; i < m && j < n; i++) 
        {
            if(s.charAt(j) == t.charAt(i)) 
            {
                pref[j] = i;
                j++;
            }
        }

        j = n - 1;
        for(int i = m - 1; i >= 0 && j >= 0; i--) 
        {
            if(s.charAt(j) == t.charAt(i)) 
            {
                suff[j] = i;
                j--;
            }
        }

        for(int i = 0; i < n; i++) 
        {
            boolean left = (i == 0 || pref[i-1] != -1);
            boolean right = (i == n-1 || suff[i+1] != -1);

            if(left && right) 
            {
                int l = (i == 0 ? -1 : pref[i-1]);
                int r = (i == n-1 ? m : suff[i+1]);

                if(r - l > 1)
                {
                    return true;
                }
            }
        }

        return false;
    }
}