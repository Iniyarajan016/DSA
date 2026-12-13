class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
          char ch=s.charAt(i);
          if(Character.isDigit(ch)){
            int j=(int)s.charAt(i-1)+(int)ch-'0';
            sb.append((char)j);
          }
          else{
            sb.append(ch);
          }
        }
        return sb.toString();
    }
}