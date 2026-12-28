class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] nums = new int[m];
        for (int i = 0; i < m; i++) {
            nums[i] = nums1[i];
        }
        int p1 = 0; 
        int p2 = 0; 
        int p = 0;  
        while (p1 < m && p2 < n) {
            if (nums[p1] <= nums2[p2]) {
                nums1[p++] = nums[p1++];
            } 
            else {
                nums1[p++] = nums2[p2++];
            }
        }
        while (p1 < m) {
            nums1[p++] = nums[p1++];
        }
        while (p2 < n) {
            nums1[p++] = nums2[p2++];
        }
    }
}