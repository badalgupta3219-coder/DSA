class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for ( int i = 0; i < nums.length; i++)
        {
            map.put( nums[i] , i);
        }
        for (int[] op : operations)
        {
            int i = map.get( op[0]);
            nums[i] = op[1];
            map.put( nums[i] , i);
        }
        return nums;
    }
}