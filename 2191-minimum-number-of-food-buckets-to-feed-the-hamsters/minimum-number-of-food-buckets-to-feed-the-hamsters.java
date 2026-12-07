class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Already fed by a bucket placed at i - 1
                if (i > 0 && hamsters.charAt(i - 1) == 'B') {
                    continue;
                }
                // Greedily place bucket to the right so it can also help i + 2
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    // Mark conceptually or skip ahead: next possible unfed hamster is at i + 2
                    i += 2;
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}