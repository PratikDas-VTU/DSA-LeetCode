class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int i = 0; i < nums.length ; i ++){
            int digitscount = 0;

            while(nums[i]>0){
                digitscount++;
                nums[i] /= 10;
            }
            if(digitscount%2 ==0) count++;
        }
        return count;
    }
}
