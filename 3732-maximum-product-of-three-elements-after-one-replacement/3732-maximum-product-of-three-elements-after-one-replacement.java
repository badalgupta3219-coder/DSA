class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int first = Math.abs(nums[0]), second = 0;
        for (int i = 1; i < n; i++) 
        {
            int x = Math.abs(nums[i]);
            if (x > first) 
            {
                second = first;
                first = x;
            } 
            else if (x > second) 
            {
                second = x;
            }
        }
        return (long)first * second * 100000;
    }
}