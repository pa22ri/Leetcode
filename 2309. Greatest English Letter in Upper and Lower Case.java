class Solution {
    public String greatestLetter(String s) {
        Set<Character> seen = new HashSet<>();
        for (char ch : s.toCharArray()) {
            seen.add(ch);
        }
        for (char ch = 'Z'; ch >= 'A'; ch--) {
            if (seen.contains(ch) && seen.contains(Character.toLowerCase(ch))) {
                return String.valueOf(ch);
            }
        }
        return "";
    }
}