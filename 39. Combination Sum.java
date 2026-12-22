class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> list=new ArrayList<>();
        int start = 0;
        func(start,list,ans,candidates,target);
        return ans;
    }
    public void func(int start, List<Integer> list, List<List<Integer>> ans,int[] candidates, int target) {
        if(target==0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        if(target<0) {
            return;
        }
        for(int i=start;i<candidates.length;i++) {
            list.add(candidates[i]);
            func(i,list,ans,candidates,target-candidates[i]);
            list.remove(list.size()-1);
        }
    }
}