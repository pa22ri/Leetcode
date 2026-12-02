class Solution {
    public int nthUglyNumber(int n) {
        int[] dp = new int[n];
        dp[0] = 1;
        int i2 = 0, i3 = 0, i5 = 0;
        for (int i = 1; i < n; i++) {
            int next2 = dp[i2] * 2;
            int next3 = dp[i3] * 3;
            int next5 = dp[i5] * 5;
            int ugly = Math.min(next2, Math.min(next3, next5));
            dp[i] = ugly;
            if (ugly == next2) {
                i2++;
            }
            if (ugly == next3) {
                i3++;
            }
            if (ugly == next5) {
                i5++;
            }
        }
        return dp[n - 1];
    }
}