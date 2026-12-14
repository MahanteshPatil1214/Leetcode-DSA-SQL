class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // Count normal pyramids (apex pointing up)
        int normalPyramids = count(grid, m, n);
        
        // Reverse the rows of the grid to count inverse pyramids (apex pointing down)
        int[][] reversedGrid = new int[m][n];
        for (int i = 0; i < m; i++) {
            reversedGrid[i] = grid[m - 1 - i].clone();
        }
        int inversePyramids = count(reversedGrid, m, n);
        
        return normalPyramids + inversePyramids;
    }

    private int count(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        int total = 0;

        // Build from bottom to top
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    dp[i][j] = 0;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    // Base cases: bottom row or left/right edges can only have height 1
                    dp[i][j] = 1;
                } else {
                    // Maximum height is 1 + min of bottom-left, bottom-center, and bottom-right
                    dp[i][j] = 1 + Math.min(dp[i + 1][j - 1], 
                                   Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                }
                
                // A pyramid of height h at (i, j) contributes (h - 1) valid pyramids (height >= 2)
                if (dp[i][j] > 1) {
                    total += dp[i][j] - 1;
                }
            }
        }
        
        return total;
    }
}
