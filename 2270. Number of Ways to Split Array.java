class Solution {
    public int waysToSplitArray(int[] nums) {
        long total = 0;
        for(int num : nums) {
            total += num;
        }
        int count = 0;
        long left = 0;
        long right = 0;
        for(int i=0;i<nums.length-1;i++) {
            left += nums[i];
            right = total - left;
            if(left>=right) {
                count++;
            }
        }
        return count;
    }
}