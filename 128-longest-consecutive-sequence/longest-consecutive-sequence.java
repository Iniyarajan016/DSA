class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>mp=new HashSet<>();
        if(nums.length == 0) return 0;
        for(int i=0;i<nums.length;i++){
            mp.add(nums[i]);
        }
        int l=Integer.MIN_VALUE;
        for(int num:mp){
            int length=1,j=1;
            if(!mp.contains(num-1)){
                while(mp.contains(num+j)){
                   length++;
                   j++;
                }
            }
            l=Math.max(length,l);
        }
        return l;
    }
}