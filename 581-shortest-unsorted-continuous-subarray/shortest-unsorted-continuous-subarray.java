class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int[]sorted=nums.clone();
        Arrays.sort(sorted);
        int start=-1,end=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=sorted[i]){
                if(start==-1){
                    start=i;
                }
                end=i;
            }
        }
        if(start==-1){
            return 0;
        }
        return end-start+1;
    }
}