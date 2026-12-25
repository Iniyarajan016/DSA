class Solution {
    public int countOfSubstrings(String word, int k) {
        int ans=0;
        for(int i=0;i<word.length();i++){
           int e=0,i_count=0,a=0,o=0,u=0,c=0;
           for(int j=i;j<word.length();j++){
            if(word.charAt(j)=='a') a++;
            else if(word.charAt(j)=='e') e++;
            else if(word.charAt(j)=='i') i_count ++;
            else if(word.charAt(j)=='o') o++;
            else if(word.charAt(j)=='u') u++;
            else c++;
            if (a > 0 && e > 0 && i_count > 0 && o > 0 && u > 0 && c == k) {
                    ans++;
                }
           }
        }
        return ans;
    }
}