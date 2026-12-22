class Solution {
    public int minDeletion(String s, int k) {
        int[] f = new int[26];

        for (char c : s.toCharArray()) f[c - 'a']++;

        int[] a = new int[26];
        int n = 0;

        for (int x : f) {
            if (x > 0) a[n++] = x;
        }

        Arrays.sort(a, 0, n);

        int ans = 0;

        for (int i = 0; i < n - k; i++) {
            ans += a[i];
        }

        return ans;
    }
}
