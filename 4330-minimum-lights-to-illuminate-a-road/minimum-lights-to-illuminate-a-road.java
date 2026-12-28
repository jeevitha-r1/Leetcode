import java.util.Arrays;

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[][] intervals = new int[n][2];
        int count = 0;

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int start = Math.max(0, i - v);
                int end = Math.min(n - 1, i + v);
                intervals[count][0] = start;
                intervals[count][1] = end;
                count++;
            }
        }

        Arrays.sort(intervals, 0, count, (a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            return Integer.compare(b[1], a[1]);
        });

        int added = 0;
        int pos = 0;
        int idx = 0;
        int maxReach = -1;

        while (pos < n) {
            while (idx < count && intervals[idx][0] <= pos) {
                maxReach = Math.max(maxReach, intervals[idx][1]);
                idx++;
            }

            if (maxReach >= pos) {
                pos = maxReach + 1;
            } else {
                added++;
                int installAt = Math.min(n - 1, pos + 1);
                int coveredEnd = Math.min(n - 1, installAt + 1);
                pos = coveredEnd + 1;
            }
        }

        return added;
    }
}