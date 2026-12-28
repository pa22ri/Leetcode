class Solution {
    public long findPermutationDifference(String s, String t) {
        long ans = 0;
        int[] arr = new int[26];
        Arrays.fill(arr,-1);
        for(int i=0;i<s.length();i++) {
            int n = t.indexOf(s.charAt(i),arr[s.charAt(i)-'a']+1);
            arr[s.charAt(i)-'a'] = n;
            ans += Math.abs(i-n);
        }
        return ans;
    }
}