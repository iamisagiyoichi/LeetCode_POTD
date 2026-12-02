class Solution {
    int[] p, sz;

    int find(int x) {
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }

    void unite(int a, int b) {
        a = find(a);
        b = find(b);

        if (a == b) return;

        if (sz[a] < sz[b]) {
            int t = a;
            a = b;
            b = t;
        }

        p[b] = a;
        sz[a] += sz[b];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        p = new int[n];
        sz = new int[n];

        for (int i = 0; i < n; i++) {
            p[i] = i;
            sz[i] = 1;
        }

        for (List<Integer> v : pairs) {
            unite(v.get(0), v.get(1));
        }

        List<List<Integer>> g = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            g.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            g.get(find(i)).add(i);
        }

        char[] a = s.toCharArray();

        for (List<Integer> v : g) {
            if (v.isEmpty()) continue;

            List<Character> t = new ArrayList<>();

            for (int i : v) {
                t.add(a[i]);
            }

            Collections.sort(t);
            Collections.sort(v);

            for (int i = 0; i < v.size(); i++) {
                a[v.get(i)] = t.get(i);
            }
        }

        return new String(a);
    }
}
