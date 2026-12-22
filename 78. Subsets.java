class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        int start = 0;
        sub(start,nums,list,ans);
        return ans;
    }
    public void sub(int start,int[] nums,List<Integer> list,List<List<Integer>> ans) {
        ans.add(new ArrayList<>(list));
        for(int j=start;j<nums.length;j++) {
            list.add(nums[j]);
            sub(j+1,nums,list,ans);
            list.remove(list.size()-1);
            // sub(i+1,nums,list,ans);
        }
    }
}