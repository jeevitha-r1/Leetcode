import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        long minPrice = Long.MAX_VALUE;
        int maxFactor = 0;

        for (int[] item : items) {
            int factor = item[0];
            long price = item[1];
            if (price < minPrice) {
                minPrice = price;
            }
            if (factor > maxFactor) {
                maxFactor = factor;
            }
        }

        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        // multCount[f] = number of items whose factor is a multiple of f
        int[] multCount = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            int total = 0;
            for (int m = f; m <= maxFactor; m += f) {
                total += freq[m];
            }
            multCount[f] = total;
        }

        // Group boosted (+2 items: 1 bought + 1 free) units by item price
        // Only profitable vs buying filler at minPrice when price <= 2 * minPrice
        TreeMap<Long, Long> boostedByPrice = new TreeMap<>();
        long priceCap = 2L * minPrice;

        for (int[] item : items) {
            int factor = item[0];
            long price = item[1];
            long freeTargets = (long) multCount[factor] - 1L; // exclude self (i != j)
            if (freeTargets > 0 && price <= priceCap) {
                boostedByPrice.merge(price, freeTargets, Long::sum);
            }
        }

        long totalItems = 0L;
        long remainingBudget = budget;

        for (Map.Entry<Long, Long> entry : boostedByPrice.entrySet()) {
            long price = entry.getKey();
            long availableBoosts = entry.getValue();
            if (remainingBudget < price) {
                break;
            }
            long take = Math.min(availableBoosts, remainingBudget / price);
            totalItems += 2L * take;
            remainingBudget -= take * price;
        }

        // Spend remaining budget on filler copies at the minimum price (+1 item each)
        totalItems += remainingBudget / minPrice;

        return (int) totalItems;
    }
}