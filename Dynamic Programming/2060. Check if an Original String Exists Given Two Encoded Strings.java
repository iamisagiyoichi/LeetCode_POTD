class Solution {
    HashMap<String, Boolean> dp = new HashMap<>();

    public boolean solve(String s1, String s2, int i, int j, int d) {
        String key = i + "," + j + "," + d;

        if(dp.containsKey(key)) return dp.get(key);

        if(i == s1.length() && j == s2.length())
            return d == 0;

        if(i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for(int k = i; k < s1.length() && k < i + 3 &&
                Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + s1.charAt(k) - '0';

                if(solve(s1, s2, k + 1, j, d + num)) {
                    dp.put(key, true);
                    return true;
                }
            }
        }

        if(j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for(int k = j; k < s2.length() && k < j + 3 &&
                Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + s2.charAt(k) - '0';

                if(solve(s1, s2, i, k + 1, d - num)) {
                    dp.put(key, true);
                    return true;
                }
            }
        }

        if(d > 0 && j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            if(solve(s1, s2, i, j + 1, d - 1)) {
                dp.put(key, true);
                return true;
            }
        }

        if(d < 0 && i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            if(solve(s1, s2, i + 1, j, d + 1)) {
                dp.put(key, true);
                return true;
            }
        }

        if(d == 0 && i < s1.length() && j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            if(solve(s1, s2, i + 1, j + 1, 0)) {
                dp.put(key, true);
                return true;
            }
        }

        dp.put(key, false);
        return false;
    }

    public boolean possiblyEquals(String s1, String s2) {
        dp.clear();
        return solve(s1, s2, 0, 0, 0);
    }
}
