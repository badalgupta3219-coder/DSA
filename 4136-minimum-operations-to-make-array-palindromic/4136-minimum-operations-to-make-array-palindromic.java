class Solution {
    Map< Integer, Integer> p;
    public int minOperations(int[] nums) {
        p = new HashMap<>();
        int n = nums.length, result = 0;
        for ( int i = 0; i < n / 2; i++)
        {
            int x = f(nums[i]);
            int y = f(nums[n - 1 - i]);
            if ( x != y)
            {
                result++;
                p.put( x, y);
            }
        }
        return result;
    }
    int f( int x)
    {
        int root = x;
       while ( p.containsKey(root)) root = p.get(root);
       while ( p.containsKey(x))
       {
        int nextNode = p.get(x);
        p.put( x, root);
        x = nextNode;
       }
       return root;
    }
}