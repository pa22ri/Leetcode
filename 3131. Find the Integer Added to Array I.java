class Solution {
    public int addedInteger(int[] nums1, int[] nums2) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for(int num : nums1) {
            max1 = Math.max(num,max1);
        }
        for(int num : nums2) {
            max2 = Math.max(num,max2);
        }
        return max2 - max1;
    }
}