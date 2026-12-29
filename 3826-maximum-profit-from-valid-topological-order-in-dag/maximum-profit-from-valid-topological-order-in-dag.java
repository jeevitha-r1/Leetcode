import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            prereq[v] |= (1 << u);
        }

        int size = 1 << n;
        long[] dp = new long[size];
        Arrays.fill(dp, -1L);
        dp[0] = 0L;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1L) continue;

            int pos = Integer.bitCount(mask) + 1;
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 && (mask & prereq[u]) == prereq[u]) {
                    int nextMask = mask | (1 << u);
                    long candidate = dp[mask] + (long) score[u] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return (int) dp[size - 1];
    }
}