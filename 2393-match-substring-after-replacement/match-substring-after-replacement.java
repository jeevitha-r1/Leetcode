class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        // canMap[oldCh][newCh] == true means oldCh can be replaced by newCh
        boolean[][] canMap = new boolean[128][128];
        for (char[] pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }

        // Try every valid starting index in s
        for (int start = 0; start <= n - m; start++) {
            boolean isMatch = true;

            for (int j = 0; j < m; j++) {
                char targetChar = sub.charAt(j);
                char windowChar = s.charAt(start + j);

                if (targetChar != windowChar && !canMap[targetChar][windowChar]) {
                    isMatch = false;
                    break;
                }
            }

            if (isMatch) {
                return true;
            }
        }

        return false;
    }
}