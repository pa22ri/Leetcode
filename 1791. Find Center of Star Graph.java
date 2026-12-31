class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<=n+1;i++) {
            ans.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            ans.get(u).add(v);
            ans.get(v).add(u);
        }
        for(int i=1;i<=n+1;i++) {
            if(ans.get(i).size()==n) {
                return i;
            }
        }
        return -1;
    }
}