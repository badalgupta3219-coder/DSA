class Solution {
    private int n;
    private int [] t;
    public int solve(int i,int[] nums){
        if(i >= n)
        {
            return 0;
        }
        if(t[i] != -1) return t[i];
        int pick = nums[i] + solve(i + 2, nums);
        int skip = solve(i + 1, nums);
        return t[i] = Math.max(pick, skip);
    }
    public int rob(int[] nums) 
    {
        n = nums.length;
        t = new int[n];
        Arrays.fill(t, -1);
        return solve(0, nums);
    }
}