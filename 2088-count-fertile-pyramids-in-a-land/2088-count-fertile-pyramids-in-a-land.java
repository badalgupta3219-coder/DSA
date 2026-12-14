class Solution {
    public int countPyramids(int[][] grid) {
        return pass(grid, true) + pass(grid, false);
    }

    int pass(int[][] grid, boolean fromBottom) {
        int m = grid.length, n = grid[0].length;
        int[] prev = new int[n];
        int[] cur = new int[n];
        int total = 0;

        for (int step = 0; step < m; step++) {
            int i = fromBottom ? m - 1 - step : step;         // rows in order, bottom-up or top-down
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    cur[j] = 0;
                } else if (step == 0 || j == 0 || j == n - 1) {
                    cur[j] = 1;
                } else {
                    cur[j] = 1 + Math.min(prev[j - 1], Math.min(prev[j], prev[j + 1]));
                }
                if (cur[j] > 1) total += cur[j] - 1;
            }
            int[] tmp = prev;                                 // this row becomes the previous row
            prev = cur;
            cur = tmp;
        }
        return total;
    }
}