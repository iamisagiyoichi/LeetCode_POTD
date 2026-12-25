class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        int start = (1 << n) - 1;

        int[] masks = new int[4];

        for (int i = 0; i < n; i++) {
            masks[0] |= (1 << i);
            if ((i + 1) % 2 == 0) masks[1] |= (1 << i);
            if ((i + 1) % 2 == 1) masks[2] |= (1 << i);
            if (i % 3 == 0) masks[3] |= (1 << i);
        }

        Set<String> vis = new HashSet<>();
        Set<Integer> ans = new HashSet<>();

        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{start, 0});
        vis.add(start + "," + 0);

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            int state = cur[0];
            int cnt = cur[1];

            if (cnt == presses) {
                ans.add(state);
                continue;
            }

            for (int i = 0; i < 4; i++) {
                int next = state ^ masks[i];
                String key = next + "," + (cnt + 1);

                if (vis.add(key)) {
                    q.offer(new int[]{next, cnt + 1});
                }
            }
        }

        return ans.size();
    }
}
