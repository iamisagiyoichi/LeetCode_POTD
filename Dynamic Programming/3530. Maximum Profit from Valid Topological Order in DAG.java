class Solution {
    public long maxProfit(int n, int[][] edges, int[] score) {
        int N = 1 << n;
        int[] pre = new int[n];

        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        long[] dp = new long[N];
        Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < N; mask++) {
            if (dp[mask] == Long.MIN_VALUE) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && (pre[i] & mask) == pre[i]) {
                    int nxt = mask | (1 << i);
                    dp[nxt] = Math.max(dp[nxt], dp[mask] + (long) score[i] * pos);
                }
            }
        }

        return dp[N - 1];
    }
}
