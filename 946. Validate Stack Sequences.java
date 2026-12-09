class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        int ind = 0;
        Stack<Integer> stack = new Stack<>();
        for(int val : pushed) {
            stack.push(val);
            while(!stack.isEmpty() && stack.peek()==popped[ind]) {
                stack.pop();
                ind++;
            }
        }
        return stack.isEmpty();
    }
}