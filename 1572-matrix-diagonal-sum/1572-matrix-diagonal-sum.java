class Solution {
    public int diagonalSum(int[][] mat) {
        int Sum = 0;
        
        for(int i = 0;i<mat.length;i++){
            for(int j = 0;j<mat[i].length;j++){
                if(i==j){
                    Sum += mat[i][j];
                } else if(i+j == mat.length -1){
                    Sum += mat[i][j];
                }

            }
        }
        return Sum;
    }
}
