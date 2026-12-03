class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int n = nums.length;
        HashMap<Long, Integer>[] dp = new HashMap[n];
        int ans = 0;

        for (int i = 0; i < n; i++) {
            dp[i] = new HashMap<>();

            for (int l = i - 1; l >= 0; l--) {
                long j = (long) nums[i] - nums[l];

                int prev = dp[l].getOrDefault(j, 0);

                dp[i].put(j, dp[i].getOrDefault(j, 0) + prev + 1);

                ans += prev;
            }
        }

        return ans;
    }
}