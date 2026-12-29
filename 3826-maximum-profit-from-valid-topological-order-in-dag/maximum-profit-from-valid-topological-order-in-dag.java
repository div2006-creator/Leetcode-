class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        int total = 1 << n;

        long[] dp = new long[total];

        Arrays.fill(dp, Long.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Long.MIN_VALUE) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int j = 0; j < n; j++) {

                if ((mask & (1 << j)) != 0) continue;

                if ((pre[j] & mask) == pre[j]) {

                    int newMask = mask | (1 << j);

                    long profit = dp[mask] + (long) score[j] * pos;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[total - 1];
    }
}