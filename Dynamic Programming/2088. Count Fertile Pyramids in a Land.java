class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int ans = 0;

        for (int k = 0; k < 2; k++) {
            int[][] dp = new int[m][n];

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] == 0) continue;

                    dp[i][j] = 1;

                    if (i > 0 && j > 0 && j < n - 1) {
                        dp[i][j] += Math.min(dp[i - 1][j - 1],
                                    Math.min(dp[i - 1][j], dp[i - 1][j + 1]));
                    }
                }
            }

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    ans += Math.max(0, dp[i][j] - 1);
                }
            }

            int[][] temp = new int[m][n];

            for (int i = 0; i < m; i++) {
                temp[i] = grid[m - 1 - i].clone();
            }

            for (int i = 0; i < m; i++) {
                grid[i] = temp[i];
            }
        }

        return ans;
    }
}
