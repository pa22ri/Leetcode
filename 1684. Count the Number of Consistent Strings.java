class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int count =0;
        HashSet<Character> set = new HashSet<>();
      for(int i=0;i<allowed.length();i++){
            char ch = allowed.charAt(i);
            set.add(ch);
        }
        for(int i=0;i<words.length;i++){
            String s = words[i];
            boolean valid = true;
            for(int j=0;j<s.length();j++){
                char ch = s.charAt(j);
                if(!set.contains(ch)){
                    valid = false;
                    break;
                }
            }
            if(valid){
                count++;
            }
        }
        return count;
    }
}