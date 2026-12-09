class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] mp = new boolean[128][128];

        for (int i = 0; i < 128; i++) mp[i][i] = true;

        for (char[] v : mappings) {
            mp[v[0]][v[1]] = true;
        }

        int n = s.length(), m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean ok = true;

            for (int j = 0; j < m; j++) {
                if (!mp[sub.charAt(j)][s.charAt(i + j)]) {
                    ok = false;
                    break;
                }
            }

            if (ok) return true;
        }

        return false;
    }
}
