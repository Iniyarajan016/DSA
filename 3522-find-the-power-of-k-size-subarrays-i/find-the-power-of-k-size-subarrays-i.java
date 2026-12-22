class Solution {
    public int solve(int[] nums, int left, int right) {
        int max = Integer.MIN_VALUE;
        for (int i = left; i < right; i++) {
            if (nums[i] - nums[i + 1] != -1)
                return -1;
            max = Math.max(nums[i+1], max);
        }
        return max;
    }

    public int[] resultsArray(int[] nums, int k) {
        int[]result=new int[nums.length-k+1];
        if (k == 1) return nums;
        int left=0,right=k-1;
        Arrays.fill(result,-1);
        int i=0;
        while(right<nums.length){
            result[i++]=solve(nums,left,right);
            left++;
            right++;
        }
        return result;
    }
}