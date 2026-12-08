class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum=0,diff=0,min=Integer.MAX_VALUE,ind=-1;
        if(nums.length==1) return 0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        long num=0;
        for(int i=0;i<nums.length;i++){
            num += nums[i];
            if(i<nums.length-1){
                diff=Math.abs((sum-num)/(nums.length-i-1)-(num/(i+1)));
            }
            else{
                diff=Math.abs((sum)/nums.length-0);
            }
            if(diff<min){
                min=diff;
                ind=i;
            }
        }
        return (int)ind;
    }
}