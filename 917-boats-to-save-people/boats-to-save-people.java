class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int left=0,right=people.length-1,count=0;
        while(left<=right){
            if(people[left]+people[right]<=limit){
                left++;
            }
            right--;
            count++;
        }
        return count;
    }
}
/*public int func(int n,int[]m,int i){
        int k=m.length-1,c=0;
        while(k!=i){
            if(m[i]+m[k]<=n && m[k]!=-1){
               c++;
               m[k]=-1;
               break;
            }
            else{
               k--;
            }
        }
        if(c==0){
            c++;
        }
        return c;
    }
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int i=0,count=0,n=people.length-1;
        while(i<people.length){
            if(people[i]==-1){
                i++;
            }
            else if(people[i]>=limit){
                count++;
                i++;
            }
            else{
                count+=func(limit,people,i);
                i++;
            }
            //i++;
        }
        return count;*/