class Solution {
    public int[] getConcatenation(int[] nums) {
        int size = 2 * nums.length;
        int[] newArray = new int[size];
        int i = 0;
        while(i < size){
            for(int j = 0;j<nums.length;j++){
                newArray[i] = nums[j] ;
                i++;
            }
        }
        return newArray;
    }
}
