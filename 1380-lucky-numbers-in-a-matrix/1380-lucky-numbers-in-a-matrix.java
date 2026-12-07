class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < matrix.length; i++) {
            int min = matrix[i][0];
            int col = 0;

            // Find row minimum and its column
            for (int j = 1; j < matrix[i].length; j++) {
                if (matrix[i][j] < min) {
                    min = matrix[i][j];
                    col = j;
                }
            }

            // Check if it is maximum in that column
            int max = matrix[0][col];
            for (int j = 1; j < matrix.length; j++) {
                if (matrix[j][col] > max) {
                    max = matrix[j][col];
                }
            }

            if (min == max) {
                list.add(min);
            }
        }

        return list;
    }
}
