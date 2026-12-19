class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> list = new ArrayList<>();
        int top = 0;
        int bot = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while ( top <= bot && left <= right){
            // left to right 
            for(int i = left ; i <= right;i++){
                list.add(matrix[top][i]);
            }
            top++;

            //top to bottom
            for(int i = top;i<= bot;i++){
                list.add(matrix[i][right]);
            }
            right--;

            if(top <= bot){
                for(int i = right;i>=left;i--){
                    list.add(matrix[bot][i]);
                }
                bot--;
            }
            if(left <= right){
                for(int i = bot ;i >= top;i--){
                    list.add(matrix[i][left]);
                }
                left++;
            }
            
        }
        return list;
    }
}
