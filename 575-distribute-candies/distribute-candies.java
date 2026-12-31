class Solution {
    public int distributeCandies(int[] candyType) {
        HashSet<Integer> mp=new HashSet<>();
        int n=candyType.length/2;
        for(int i:candyType){
            mp.add(i);
        }
        if(mp.size()>=n) return n;
        return mp.size();
    }
}