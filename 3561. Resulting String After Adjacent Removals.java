class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        StringBuilder str = new StringBuilder();
        for(int i=0;i<s.length();i++) {
            if(!stack.isEmpty() && con(stack.peek(),s.charAt(i))) {
                stack.pop();
            }
            else {
                stack.push(s.charAt(i));
            }
        }
        while(!stack.isEmpty()) {
            str.append(stack.pop());
        }
        return str.reverse().toString();
    }
    private boolean con(char a,char b) {
        int d = Math.abs(a-b);
        return d == 1 || d == 25;
    }
}