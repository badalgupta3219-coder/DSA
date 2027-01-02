class Solution {
    public int longestValidSubarray(int[] nums) {
        int n = nums.length;
        int maxLen = 0;
        for ( int i = 0; i < n; i++)
        {
            if ( n - 1 <= maxLen) break;
            long sum = 0;
            for ( int j = i; j < n; j++)
            {
                sum += nums[j];
                int len = j - i + 1;
                if ( len >= 2 && sum % len == 0 && len > maxLen)
                {
                    long avg = sum / len;
                    boolean found = false;
                    for ( int d = i; d <= j; d++)
                    {
                        if ( nums[d] == avg)
                        {
                            found = true;
                            break;
                        }
                    }
                    if (!found) maxLen = len;
                }
            }
        }
        return maxLen;
    }
}