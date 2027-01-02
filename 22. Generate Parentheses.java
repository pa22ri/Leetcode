class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        StringBuilder s = new StringBuilder();
        generate(ans,s,0,0,n);
        return ans;
    }
    public static void generate(List<String> ans,StringBuilder s,int open,int close,int n) {
        if(s.length()==2*n) {
            ans.add(s.toString());
            return;
        }
        if(open<n) {
            s.append("(");
            generate(ans,s,open+1,close,n);
            s.deleteCharAt(s.length()-1);
        }
        if(close<open) {
            s.append(")");
            generate(ans,s,open,close+1,n);
            s.deleteCharAt(s.length()-1);
        }
    }
}