class Solution {
    int m, n;
    public int countPyramids(int[][] grid) {
        m = grid.length;
        n = grid[0].length;

        return pyramids(0, 0, grid) + invPyramids(m - 1, n - 1, grid);
    }
    int pyramids(int s, int e, int[][] grid) 
    {
        int ans = 0;
        for(int i = s; i < m; i++) 
        {
            for(int j = e; j < n; j++) 
            {
                if(grid[i][j] == 1) 
                {
                    int d = 1;
                    while(i + d < m && j - d >= 0 && j + d < n) 
                    {
                        boolean flag = true;
                        for(int k = j - d; k <= j + d; k++) 
                        {
                            if(grid[i + d][k] == 0) 
                            {
                                flag = false;
                                break;
                            }
                        }
                        if(!flag) break;
                        ans++;
                        d++;
                    }
                }
            }
        }
        return ans;
    }

    int invPyramids(int s, int e, int[][] grid) 
    {
        int ans = 0;
        for(int i = s; i >= 0; i--) 
        {
            for(int j = e; j >= 0; j--) 
            {
                if(grid[i][j] == 1) 
                {
                    int d = 1;
                    while(i - d >= 0 && j - d >= 0 && j + d < n) 
                    {
                        boolean flag = true;
                        for(int k = j - d; k <= j + d; k++) 
                        {
                            if(grid[i - d][k] == 0) 
                            {
                                flag = false;
                                break;
                            }
                        }
                        if(!flag) break;
                        ans++;
                        d++;
                    }
                }
            }
        }
        return ans;
    }
}