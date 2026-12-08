class Solution {
    public int minimumAverageDifference(int[] nums) {
        long s = 0, p = 0;
        for (int x : nums) s += x;

        long mn = Long.MAX_VALUE;
        int ans = 0, n = nums.length;

        for (int i = 0; i < n; i++) {
            p += nums[i];
            long a = p / (i + 1);
            long b = (n - i - 1) > 0 ? (s - p) / (n - i - 1) : 0;
            long d = Math.abs(a - b);

            if (d < mn) {
                mn = d;
                ans = i;
            }
        }

        return ans;
    }
}
