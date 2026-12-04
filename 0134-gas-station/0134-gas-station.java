class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = cost.length;
        int totalKamai = 0;
        int totalKharch = 0;
        for ( int x : gas) totalKamai += x;
        for ( int x : cost) totalKharch += x;
        if ( totalKharch > totalKamai) return -1;
        int total = 0;
        int result = 0;
        for ( int i = 0; i < n; i++)
        {
            total += gas[i] - cost[i];
            if ( total < 0)
            {
                result = i + 1;
                total = 0;
            }
        }
        return result;
    }
}