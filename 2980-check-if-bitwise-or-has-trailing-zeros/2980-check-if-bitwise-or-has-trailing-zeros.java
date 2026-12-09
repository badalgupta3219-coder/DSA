class Solution {
    public boolean hasTrailingZeros(int[] nums) {
        int n = nums.length;
        for(int i = 0; i < n; i++)
        {
            for(int j = i + 1; j < n; j++)
            {
                int ans = nums[i] | nums[j];
                String s = Integer.toBinaryString(ans);
                if(s.charAt(s.length() - 1) == '0')
                {
                    return true;
                }
            }
        }
        return false;            
    }
}