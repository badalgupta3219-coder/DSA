class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();
        for ( int i = 0; i < m; i++)
        {
            for ( int j = 0; j < n; j++)
            {
                if ( land[i][j] != 1) continue;
                if ( i > 0 && land[i - 1][j] == 1) continue;
                if ( j > 0 && land[i][j - 1] == 1) continue;
                int r = i;
                while ( r + 1 < m && land[r + 1][j] == 1) r++;
                int c = j;
                while ( c + 1 < n && land[i][c + 1] == 1) c++;
                result.add(new int[]{i, j, r, c});
            }
        }
        return result.toArray(new int[0][]);
    }
}