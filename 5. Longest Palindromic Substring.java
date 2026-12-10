class Solution {
    public String longestPalindrome(String s) {
        int max = 0;
        HashSet<String> set = new HashSet<>();
        for(int i=0;i<s.length();i++) {
            int l = i-1;
            int r = i+1;
            String a = "" + s.charAt(i);
            set.add(a);
            while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)) {
                String s2 = "" + s.charAt(l) + a + s.charAt(r);
                set.add(s2);
                a = s2;
                l--;
                r++;
            }
        }
        for(int i=0;i<s.length()-1;i++) {
            if(s.charAt(i)==s.charAt(i+1)) {
                String a = ""  + s.charAt(i) + s.charAt(i+1);
                set.add(a);
                int l = i-1;
                int r = i+2;
                while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)) {
                    String s2 = "" + s.charAt(l) + a + s.charAt(r);
                    set.add(s2);
                    a = s2;
                    l--;
                    r++; 
                }
            }
        }
        List<String> list = new ArrayList<>(set);
        String ans = " ";
        for(String str : list) {
            if(max<str.length()) {
                max = str.length();
                ans = str;
            } 
        }
        return ans;
    }
}