class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // endHere[i]: length of longest non-decreasing subarray ending at index i
        int[] endHere = new int[n];
        endHere[0] = 1;
        int ans = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                endHere[i] = endHere[i - 1] + 1;
            } else {
                endHere[i] = 1;
            }
            ans = Math.max(ans, endHere[i]);
        }

        // startHere[i]: length of longest non-decreasing subarray starting at index i
        int[] startHere = new int[n];
        startHere[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                startHere[i] = startHere[i + 1] + 1;
            } else {
                startHere[i] = 1;
            }
        }

        // Try replacing nums[i]
        for (int i = 0; i < n; i++) {
            int left = (i > 0) ? endHere[i - 1] : 0;
            int right = (i + 1 < n) ? startHere[i + 1] : 0;

            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left + 1 + right);
            } else {
                ans = Math.max(ans, Math.max(left + 1, right + 1));
            }
        }

        return ans;
    }
}