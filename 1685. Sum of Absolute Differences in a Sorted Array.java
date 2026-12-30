class Solution {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int totalSum = 0;
        for(int i = 0; i < n; i++) {
            totalSum += nums[i];
        }
        int prefixSum = 0;
        for(int i = 0; i < n; i++) {
            int left = nums[i] * i - prefixSum;
            int right = totalSum - prefixSum - nums[i] * (n - i);
            ans[i] = left + right;
            prefixSum += nums[i];
        }
        return ans;
    }
}