class Solution {
    public int minDeletion(String s, int k) {
        int[]freq=new int[26];
        int min=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                min++;
            }
        }
        int sum=0;
        if(min<=k) return 0;
        int c=min-k;
        for(int i=0;i<26&&c!=0;i++){
            if(freq[i]!=0){
                sum+=freq[i];
                c--;
            }
        }
        return sum;
    }
}