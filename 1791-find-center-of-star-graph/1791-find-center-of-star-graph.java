class Solution {
    public int findCenter(int[][] edges) {
        int n = 1;
        for(int[]e : edges)
        {
            n = Math.max(n , Math.max(e[0] , e[1]));
        }
        int[]arr = new int[n + 1];
        for(int[]e : edges)
        {
            arr[e[0]]++;
            arr[e[1]]++;
        } 
        for(int i = 0; i <= n; i++)
        {
            if(arr[i] == n - 1)
            {
                return i;
            }
        }
        return 0;
    }
}