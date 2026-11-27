class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int minPrice = Integer.MAX_VALUE;
        int[] bonuses = new int[n];

        for (int i = 0; i < n; i++) {
            int fi = items[i][0];
            int cnt = 1;
            for (int j = 0; j < n; j++) {
                minPrice = Math.min(minPrice, items[j][1]);
                if (i != j && items[j][0] % fi == 0) {
                    cnt++;
                }
            }
            bonuses[i] = cnt;
        }

        int[] dp = new int[budget + 1];
        for (int i = 0; i < n; i++) {
            int price = items[i][1];
            int bonus = bonuses[i];
            for (int b = budget; b >= price; b--) {
                dp[b] = Math.max(dp[b], dp[b - price] + bonus);
            }
        }

        int ans = 0;
        for (int b = 0; b <= budget; b++) {
            int extra = (budget - b) / minPrice;
            ans = Math.max(ans, dp[b] + extra);
        }

        return ans;
    }
}