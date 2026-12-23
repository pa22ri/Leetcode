class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        int start = 0;
        Arrays.sort(candidates);
        sum(start,candidates,list,ans,target);
        return ans;
    }
    public void sum(int start,int[] candidates,List<Integer> list,List<List<Integer>> ans,int target) {
        if(target==0) {
            ans.add(new ArrayList<>(list));
        }
        for(int i=start;i<candidates.length;i++) {
            if(target<0) {
                break;
            }
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }
            list.add(candidates[i]);
            sum(i+1,candidates,list,ans,target-candidates[i]);
            list.remove(list.size()-1);
        }
    }
}