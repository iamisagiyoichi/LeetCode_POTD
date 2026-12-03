class Solution {
    List<Integer> topo(ArrayList<ArrayList<Integer>> adj, int[] in) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < adj.size(); i++) {
            if (in[i] == 0) q.offer(i);
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            res.add(u);

            for (int v : adj.get(u)) {
                if (--in[v] == 0) q.offer(v);
            }
        }

        if (res.size() != adj.size()) return new ArrayList<>();
        return res;
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = m++;
        }

        ArrayList<ArrayList<Integer>> ga = new ArrayList<>();
        ArrayList<ArrayList<Integer>> ia = new ArrayList<>();

        for (int i = 0; i < m; i++) ga.add(new ArrayList<>());
        for (int i = 0; i < n; i++) ia.add(new ArrayList<>());

        int[] gd = new int[m];
        int[] id = new int[n];

        for (int i = 0; i < n; i++) {
            for (int x : beforeItems.get(i)) {
                if (group[x] == group[i]) {
                    ia.get(x).add(i);
                    id[i]++;
                } else {
                    ga.get(group[x]).add(group[i]);
                    gd[group[i]]++;
                }
            }
        }

        List<Integer> go = topo(ga, gd);
        if (go.size() != m) return new int[0];

        List<Integer> io = topo(ia, id);
        if (io.size() != n) return new int[0];

        ArrayList<ArrayList<Integer>> items = new ArrayList<>();

        for (int i = 0; i < m; i++) items.add(new ArrayList<>());

        for (int x : io) {
            items.get(group[x]).add(x);
        }

        int[] ans = new int[n];
        int k = 0;

        for (int g : go) {
            for (int x : items.get(g)) {
                ans[k++] = x;
            }
        }

        return ans;
    }
}
