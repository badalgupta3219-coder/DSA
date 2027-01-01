class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int curSum = nums[0];
        int highestSum = nums[0];
        for ( int i = 1; i < n; i++)
        {
            curSum = Math.max(nums[i], curSum + nums[i]);
            highestSum = Math.max( highestSum, curSum);
        }
        return highestSum;
    }
}