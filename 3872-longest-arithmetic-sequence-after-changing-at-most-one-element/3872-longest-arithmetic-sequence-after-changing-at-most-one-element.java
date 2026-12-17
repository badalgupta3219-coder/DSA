class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if ( n <= 3)
        {
            return n;
        }
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        for ( int i = 2; i < n; i++)
        {
            if ((long) nums[i] - nums[i - 1] == (long) nums[ i - 1] - nums[ i - 2])
            {
                left[i] = left[i - 1] + 1;
            }
            else
            {
                left[i] = 2;
            }
        }
        int[] right = new int[n];
        right[ n - 1] = 1;
        right[ n - 2] = 2;
        for ( int i = n - 3; i >= 0; i--)
        {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[ i + 1])
            {
                right[i] = right[ i + 1] + 1;
            }
            else
            {
                right[i] = 2;
            }
        }
        int res = 3;
        for ( int i = 0; i < n; i++)
        {
            if ( i > 0) res = Math.max(res, left[ i - 1] + 1);
            if ( i < n - 1) res = Math.max(res, right[i + 1] + 1);
            if ( i > 0 && i < n - 1)
            {
                long gap = (long) nums[i + 1] - nums[ i - 1];
                if ( gap % 2 == 0)
                {
                    long d = gap / 2;
                    int leftLen = ( i >= 2 && (long) nums[ i - 1] - nums[ i - 2] == d) ? left[i - 1] : 1;
                    int rightLen = ( i <= n - 3 && (long)nums[ i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                    res = Math.max(res, leftLen + 1 + rightLen);
                }
            }
        }
        return res;
    }
}