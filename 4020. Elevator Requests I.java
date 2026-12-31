class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int ans = requests[0];
        int m = requests.length;
        if(n<m) {
            return m-1;
        }
        for(int i=1;i<m;i++) {
            if(i<n) {
                ans += Math.abs(requests[i]-requests[i-1]);
            }
        }
        return ans;
    }
}