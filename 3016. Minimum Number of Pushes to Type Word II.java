class Solution {
    public int minimumPushes(String word) {
        int n = word.length();
        int[] freq = new int[26];
        for(int i=0;i<word.length();i++) {
            freq[word.charAt(i)-'a']++;
        }
        Arrays.sort(freq);
        int count = 0;
        int push = 0;
        for(int i=25;i>=0;i--) {
            int current = 25 - i;
            if(current%8==0) {
                push++;
            }
            count += freq[i] * push;
        }
        return count;
    }
}