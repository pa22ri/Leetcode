class Solution {
    public String convert(String s, int numRows) {
        int n = s.length();
        if (numRows == 1 || n <= numRows) {
            return s;
        }
        char[][] arr = new char[numRows][n];
        int i = 0;  
        int r = 0;  
        int c = 0;  
        while (i < n) {
            while (r < numRows && i < n) {
                arr[r][c] = s.charAt(i);
                i++;
                r++;
            }
            
            r -= 2; 
            c++;    
            while (r > 0 && c < n && i < n) {
                arr[r][c] = s.charAt(i);
                i++;
                r--;
                c++;
            }
        }
        StringBuilder str = new StringBuilder();
        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < c; col++) { 
                if (arr[row][col] != '\u0000') {
                    str.append(arr[row][col]);
                }
            }
        }
        return str.toString();
    }
}
