class Solution {
    public String sortVowels(String s) {
        List<Character> list = new ArrayList<>();
        StringBuilder str = new StringBuilder();
        for(int i=0;i<s.length();i++) {
            if(isVowel(s.charAt(i))){
                    list.add(s.charAt(i));
            }
        }
        Collections.sort(list);
        int index = 0;
        for(int i=0;i<s.length();i++) {
            if(isVowel(s.charAt(i))) {
                str.append(list.get(index++));

            }
            else {
                str.append(s.charAt(i));
            }
        }
        return str.toString();
    }
    private boolean isVowel(char ch) {
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
            return true;
        }
        return false;
    }
}