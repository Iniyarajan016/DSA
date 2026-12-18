class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> m=new ArrayList<>();
        int top=0;
        int bottom=matrix.length-1;
        int left=0;
        int right=matrix[0].length-1;
        while(left<=right && top<=bottom){
            for(int j=left;j<=right;j++){
                m.add(matrix[top][j]);
            }
            top++;
            for(int i=top;i<=bottom;i++){
                m.add(matrix[i][right]);
            }
            right--;
            if(top<=bottom){
                for(int j=right;j>=left;j--){
                    m.add(matrix[bottom][j]);
                }
            }
            bottom--;
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    m.add(matrix[i][left]);
                }
            }
            left++;
        }
        return m;
    }
}