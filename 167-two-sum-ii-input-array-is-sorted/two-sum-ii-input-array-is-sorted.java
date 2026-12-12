class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n1=0,n2=numbers.length-1;
        int []arr=new int[2];
        while(n1<n2){
            int add=numbers[n1]+numbers[n2];
            if(add<target){
                n1++;
            }
            else if(add==target){
                arr[0]=n1+1;
                arr[1]=n2+1;
                return arr;
            }
            else{
                n2--;
            }
        }
        return arr;
    }
}