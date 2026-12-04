class Solution {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        int valid = -1;
        int inValid = -1;
        int answer = 0;
        for ( int i = 0; i < nums.length; i++)
        {
            if ( nums[i] > right)
            {
                inValid = i;
            }
            if ( nums[i] >= left && nums[i] <= right)
            {
                valid = i;
            }
            if ( valid > inValid)
            {
                answer += valid - inValid;
            }
        }
        return answer;
    }
}