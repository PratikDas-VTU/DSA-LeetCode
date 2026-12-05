class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int [][] arr = new int[m][n];
        int l = indices.length;

        for(int i = 0;i<l;i++){
            int row = indices[i][0];
            for(int j = 0;j<n;j++){
                arr[row][j]++; 
            }
            int col =indices[i][1];
            for(int j = 0;j<m;j++){
                arr[j][col]++; 
            }

        }
        int count = 0;
        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                if ( arr[i][j] % 2 != 0) count++;
            }
        }
        return count;
    }
}
