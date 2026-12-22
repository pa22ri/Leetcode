class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Arrays.sort(nums);
        int start = 0;
        subset(start,nums,list,ans);
        return ans;
    }
    public void subset(int start,int[] nums,List<Integer> list,List<List<Integer>> ans) {
        ans.add(new ArrayList<>(list));
        // List<Integer> temp = new ArrayList<>(list);
        // if(!ans.contains(temp)) {
        // }
        for(int i=start;i<nums.length;i++) {
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            list.add(nums[i]);
            subset(i+1,nums,list,ans);
            list.remove(list.size()-1);
        }
    }
}