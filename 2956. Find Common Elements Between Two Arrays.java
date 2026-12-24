class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();
        for(int n : nums1) {
            s1.add(n);
        }
        for(int n : nums2) {
            s2.add(n);
        }
        int ans1 = 0;
        int ans2 = 0;
        for(int n : nums1) {
            if(s2.contains(n)) {
                ans1++;
            }
        }
        for(int n : nums2) {
            if(s1.contains(n)) {
                ans2++;
            }
        }
        return new int[]{ans1,ans2};
    }
}