class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        for (String k : words) {
            sb.append(k);
            if(sb.length()==s.length() && s.equals(sb.toString())) return true;
            if(sb.length()>s.length()) return false;
        }
        return false;
    }
}