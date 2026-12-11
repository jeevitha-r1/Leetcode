class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        // Check if s is already a subsequence of t (0 replacements)
        if (isSubsequence(s, t)) {
            return true;
        }

        // pref[i]: smallest index in t where s[0..i-1] finishes matching, or m if impossible
        int[] pref = new int[n + 1];
        pref[0] = -1;
        int tIdx = 0;
        for (int i = 0; i < n; i++) {
            while (tIdx < m && t.charAt(tIdx) != s.charAt(i)) {
                tIdx++;
            }
            if (tIdx < m) {
                pref[i + 1] = tIdx;
                tIdx++;
            } else {
                for (int k = i + 1; k <= n; k++) {
                    pref[k] = m;
                }
                break;
            }
        }

        // suff[i]: largest index in t where s[i..n-1] starts matching, or -1 if impossible
        int[] suff = new int[n + 1];
        suff[n] = m;
        tIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (tIdx >= 0 && t.charAt(tIdx) != s.charAt(i)) {
                tIdx--;
            }
            if (tIdx >= 0) {
                suff[i] = tIdx;
                tIdx--;
            } else {
                for (int k = i; k >= 0; k--) {
                    suff[k] = -1;
                }
                break;
            }
        }

        // Try replacing s[i] with any character
        for (int i = 0; i < n; i++) {
            int leftEnd = pref[i];
            int rightStart = suff[i + 1];
            // Need at least one character in t strictly between leftEnd and rightStart
            if (leftEnd != m && rightStart != -1 && leftEnd + 2 <= rightStart) {
                return true;
            }
        }

        return false;
    }

    private boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}