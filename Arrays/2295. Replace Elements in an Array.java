class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> mp = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            mp.put(nums[i], i);
        }

        for(int[] op : operations) {
            int x = op[0], y = op[1];
            int idx = mp.get(x);
            mp.remove(x);
            mp.put(y, idx);
            nums[idx] = y;
        }

        return nums;
    }
}
