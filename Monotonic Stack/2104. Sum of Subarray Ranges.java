class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] a = new int[n], b = new int[n];
        Stack<Integer> st = new Stack<>();
        long ans = 0;

        for (int i = 0; i < n; i++) {
            while (!st.empty() && nums[st.peek()] < nums[i])
                st.pop();

            a[i] = st.empty() ? i + 1 : i - st.peek();
            st.push(i);
        }

        st.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.empty() && nums[st.peek()] <= nums[i])
                st.pop();

            b[i] = st.empty() ? n - i : st.peek() - i;
            st.push(i);
        }

        for (int i = 0; i < n; i++)
            ans += (long) nums[i] * a[i] * b[i];

        st.clear();

        for (int i = 0; i < n; i++) {
            while (!st.empty() && nums[st.peek()] > nums[i])
                st.pop();

            a[i] = st.empty() ? i + 1 : i - st.peek();
            st.push(i);
        }

        st.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.empty() && nums[st.peek()] >= nums[i])
                st.pop();

            b[i] = st.empty() ? n - i : st.peek() - i;
            st.push(i);
        }

        for (int i = 0; i < n; i++)
            ans -= (long) nums[i] * a[i] * b[i];

        return ans;
    }
}
