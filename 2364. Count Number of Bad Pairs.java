class Solution {
    public long countBadPairs(int[] nums) {
        long count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            int key = nums[i] - i;
            if(map.containsKey(key)) {
                count += map.get(key);
            }
            map.put(key, map.getOrDefault(key, 0) + 1);
        }
        long total = (long) nums.length * (nums.length - 1) / 2;
        return total - count;
    }
}