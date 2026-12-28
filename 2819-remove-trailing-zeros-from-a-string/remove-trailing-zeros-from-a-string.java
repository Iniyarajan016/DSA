class Solution {
    public String removeTrailingZeros(String s) {
        int right = s.length() - 1;
        
        while (right >= 0 && s.charAt(right) == '0') {
            right--;
        }
        
        return s.substring(0, right + 1);
    }
}
