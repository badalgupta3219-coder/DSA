class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        long sum = 0;

        for (int i = 0; i < n; i++) 
        {
            sum += nums[i];
            if (sum == k) 
            {
                if (i == n - 1) return new int[]{};
                for (int j = i + 1; j < n; j++) 
                {
                    if (nums[i] != nums[j]) 
                    {
                        swap(nums, i, j);
                        return nums;
                    }
                }
                for (int j = i - 1; j >= 0; j--) 
                {
                    if (nums[j] != nums[i + 1]) 
                    {
                        swap(nums, j, i + 1);
                        return nums;
                    }
                }
                return new int[]{};
            }
        }
        return nums;
    }

    void swap(int[] nums, int i, int j) 
    {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}