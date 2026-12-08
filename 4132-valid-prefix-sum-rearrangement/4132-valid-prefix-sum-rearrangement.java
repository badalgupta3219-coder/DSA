class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        long sum = 0;
        Map< Integer, Integer> f  = new HashMap<>();
        for ( int num : nums)
        {
            sum += num;
            f.put( num, f.getOrDefault( num, 0) + 1); 
        }
        if ( sum == k) return new int[0];
        if ( sum < k) return nums;
        if ( f.size() == 1) return ( k % nums[0] == 0) ? new int[0] : nums;
        Integer[] order = new Integer[nums.length];
        for ( int i = 0; i < nums.length; i++)
        {
            order[i] = nums[i];
        }
        Arrays.sort( order, (a, b) -> {
            int cmp = Integer.compare(f.get(b), f.get(a));
            return cmp != 0 ? cmp : Integer.compare( a, b);
        });
        for ( int i = 0; i < nums.length; i++)
        {
            nums[i] = order[i];
        }
        if ( dfs ( nums, 0, 0L, k))
        {
            return nums;
        }
        return new int[0];
    }
    private boolean dfs ( int[] nums, int start, long currSum, long k)
    {
        if ( currSum > k || start == nums.length)
        {
            return true;
        }
        Set< Integer> t = new HashSet<>();
        for ( int i = start; i < nums.length; i++)
        {
            int val = nums[i];
            if ( currSum + val == k)
            {
                continue;
            }
            if ( i > start)
            {
                if ( t == null)
                {
                    t = new HashSet<>();
                    t.add( nums[start]);
                }
                if ( !t.add(val))
                {
                    continue;
                }
            }
            swap ( nums, start, i);
            if ( dfs ( nums, start + 1, currSum + val, k))
            {
                return true;
            }
            swap ( nums, start, i);
        }
        return false;
    }
    private void swap ( int[] nums, int i, int j)
    {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}