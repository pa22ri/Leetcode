class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder();
        for(int i=0;i<s.length();i++) {
            if(Character.isDigit(s.charAt(i))) {
                str.append((char)((s.charAt(i-1))+(s.charAt(i)-'0')));
            }
            else {
                str.append(s.charAt(i));
            }
        }
        return str.toString();
    }
}