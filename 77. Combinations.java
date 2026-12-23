class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        int start = 1;
        comb(start,n,list,ans,k);
        return ans;
    }
    public void comb(int start,int n,List<Integer> list,List<List<Integer>> ans,int k) {
        if(list.size()==k) {
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=start;i<=n-(k-list.size())+1;i++) {
            list.add(i);
            comb(i+1,n,list,ans,k);
            list.remove(list.size()-1);
        }
    }
}