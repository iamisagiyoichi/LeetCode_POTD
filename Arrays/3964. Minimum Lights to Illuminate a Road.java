class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] vis = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                for (int j = l; j <= r; j++) {
                    vis[j] = true;
                }
            }
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                ans++;
                int p = Math.min(n - 1, i + 1);

                for (int j = Math.max(0, p - 1); j <= Math.min(n - 1, p + 1); j++) {
                    vis[j] = true;
                }
            }
        }

        return ans;
    }
}
