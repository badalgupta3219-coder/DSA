class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int total = 0;
        int[][] f = new int[m][n];

        for (int i = m - 1; i >= 0; i--) {                    // pyramids, apex on top: look at the row below
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    f[i][j] = 0;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    f[i][j] = 1;                              // no room to grow
                } else {
                    f[i][j] = 1 + Math.min(f[i + 1][j - 1], Math.min(f[i + 1][j], f[i + 1][j + 1]));
                }
                if (f[i][j] > 1) total += f[i][j] - 1;        // heights 2..f all count
            }
        }

        for (int i = 0; i < m; i++) {                         // inverse pyramids: look at the row above
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    f[i][j] = 0;
                } else if (i == 0 || j == 0 || j == n - 1) {
                    f[i][j] = 1;
                } else {
                    f[i][j] = 1 + Math.min(f[i - 1][j - 1], Math.min(f[i - 1][j], f[i - 1][j + 1]));
                }
                if (f[i][j] > 1) total += f[i][j] - 1;
            }
        }
        return total;
    }
}