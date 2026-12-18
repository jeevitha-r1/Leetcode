class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        long totalCost = prefixCost[n];

       
        for (int i = n - 1; i >= 0; i--) {
            long minCost = Long.MAX_VALUE;
            long remainingCost = totalCost - prefixCost[i];
            long kShift = (long) k * remainingCost;

            for (int j = i + 1; j <= n; j++) {
                long subCost = prefixNums[j] * (prefixCost[j] - prefixCost[i]);
                minCost = Math.min(minCost, subCost + kShift + dp[j]);
            }

            dp[i] = minCost;
        }

        return dp[0];
    }
}