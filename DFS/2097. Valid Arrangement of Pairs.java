class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> deg = new HashMap<>();

        for(int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).addLast(p[1]);
            deg.put(p[0], deg.getOrDefault(p[0], 0) + 1);
            deg.put(p[1], deg.getOrDefault(p[1], 0) - 1);
        }

        int s = pairs[0][0];

        for(int u : deg.keySet()) {
            if(deg.get(u) == 1) {
                s = u;
                break;
            }
        }

        List<Integer> path = new ArrayList<>();
        dfs(s, adj, path);

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for(int i = 1; i < path.size(); i++) {
            ans[i - 1][0] = path.get(i - 1);
            ans[i - 1][1] = path.get(i);
        }

        return ans;
    }

    void dfs(int u, Map<Integer, Deque<Integer>> adj, List<Integer> path) {
        Deque<Integer> q = adj.get(u);

        while(q != null && !q.isEmpty()) {
            int v = q.pollLast();
            dfs(v, adj, path);
        }

        path.add(u);
    }
}
