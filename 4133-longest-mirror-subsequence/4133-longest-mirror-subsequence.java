class Solution {
    public int longestMirrorSubsequence(int[] nums) {
        int n = nums.length;
        int maxSum = 0;
        for (int i = 0; i < n; ++i) 
        {
            nums[i] += 20;
            maxSum += nums[i];
        }

        boolean[][][] pfxdp = new boolean[n + 1][n + 1][maxSum + 1];
        boolean[][][] sfxdp = new boolean[n + 2][n + 1][maxSum + 1];

        for (int i = 0; i <= n; ++i) 
        {
            pfxdp[i][0][0] = true;
            sfxdp[i][0][0] = true;
        }
        sfxdp[n + 1][0][0] = true;

        for (int i = 1; i <= n; ++i) 
        {
            int val = nums[i - 1];
            for (int j = 1; j <= n; ++j) 
            {
                for (int k = 0; k <= maxSum; ++k) 
                {
                    pfxdp[i][j][k] = pfxdp[i - 1][j][k];
                    if (k - val >= 0) 
                    {
                        pfxdp[i][j][k] |= pfxdp[i - 1][j - 1][k - val];
                    }
                }
            }
        }

        for (int i = n; i >= 1; --i) 
        {
            int val = nums[i - 1];
            for (int j = 1; j <= n; ++j) 
            {
                for (int k = 0; k <= maxSum; ++k) 
                {
                    sfxdp[i][j][k] = sfxdp[i + 1][j][k];
                    if (k - val >= 0) 
                    {
                        sfxdp[i][j][k] |= sfxdp[i + 1][j - 1][k - val];
                    }
                }
            }
        }

        int ans = 1;
        for (int i = 1; i <= n; ++i) 
        {
            for (int j = 1; j <= n; ++j) 
            {
                for (int k = 0; k <= maxSum; ++k) 
                {
                    if (pfxdp[i][j][k]) 
                    {
                        if (sfxdp[i + 1][j][k]) {
                            ans = Math.max(ans, 2 * j);
                        }
                        if (i + 2 <= n && sfxdp[i + 2][j][k]) 
                        {
                            ans = Math.max(ans, 2 * j + 1);
                        }
                    }
                }
            }
        }
        return ans;
    }
}