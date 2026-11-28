class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        long minPrice = Long.MAX_VALUE;
        int maxFactor = 0;

        for (int i = 0; i < n; i++) {
            int f = items[i][0];
            long p = items[i][1];
            if (p < minPrice) minPrice = p;
            if (f > maxFactor) maxFactor = f;
        }

        int[] multCount = new int[maxFactor + 1];
        for (int i = 0; i < n; i++) {
            multCount[items[i][0]]++;
        }

        // Accumulate multiples in place: multCount[f] becomes count of items with factor a multiple of f
        for (int f = 1; f <= maxFactor; f++) {
            for (int m = f + f; m <= maxFactor; m += f) {
                multCount[f] += multCount[m];
            }
        }

        long priceCap = 2L * minPrice;
        int candidateCount = 0;
        long[] prices = new long[n];
        long[] boosts = new long[n];

        for (int i = 0; i < n; i++) {
            long p = items[i][1];
            if (p <= priceCap) {
                int gain = multCount[items[i][0]] - 1;
                if (gain > 0) {
                    prices[candidateCount] = p;
                    boosts[candidateCount] = gain;
                    candidateCount++;
                }
            }
        }

        // Insertion sort on primitive arrays avoids TreeMap/Map.Entry boxing & node allocations
        for (int i = 1; i < candidateCount; i++) {
            long p = prices[i];
            long b = boosts[i];
            int j = i - 1;
            while (j >= 0 && prices[j] > p) {
                prices[j + 1] = prices[j];
                boosts[j + 1] = boosts[j];
                j--;
            }
            prices[j + 1] = p;
            boosts[j + 1] = b;
        }

        long totalItems = 0L;
        long rem = budget;

        for (int i = 0; i < candidateCount; i++) {
            long p = prices[i];
            if (rem < p) break;
            long take = boosts[i];
            long maxAffordable = rem / p;
            if (maxAffordable < take) take = maxAffordable;
            totalItems += 2L * take;
            rem -= take * p;
        }

        totalItems += rem / minPrice;
        return (int) totalItems;
    }
}