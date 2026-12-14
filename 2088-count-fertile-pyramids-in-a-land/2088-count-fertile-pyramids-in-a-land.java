class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        int[][] pre = new int[m][n + 1];                      // pre[i][j] = ones in row i, columns 0..j-1
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                pre[i][j + 1] = pre[i][j] + grid[i][j];
            }
        }

        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) continue;

                for (int h = 2; i + h - 1 < m; h++) {         // pyramid, apex on top
                    int row = i + h - 1;
                    int l = j - (h - 1), r = j + (h - 1);
                    if (l < 0 || r >= n) break;               // sticks out of the grid
                    if (pre[row][r + 1] - pre[row][l] != r - l + 1) break;   // not all fertile
                    count++;
                }

                for (int h = 2; i - h + 1 >= 0; h++) {        // inverse pyramid, apex at the bottom
                    int row = i - h + 1;
                    int l = j - (h - 1), r = j + (h - 1);
                    if (l < 0 || r >= n) break;
                    if (pre[row][r + 1] - pre[row][l] != r - l + 1) break;
                    count++;
                }
            }
        }
        return count;
    }
}