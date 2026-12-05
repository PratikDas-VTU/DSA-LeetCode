class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        if((nums.length == 1) && nums[0]==0) return 0;
        if((nums.length == 1) && nums[0]==1) return 1;
        
        int j = 0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i] != 1){
                j = 0;
            }else{
                j++;
                if(j>max){
                    max = j;
                }
            }
        }
        return max;

    }
}
