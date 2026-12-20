class Solution {
    public int majorityElement(int[] nums) {
        
        for(int i = 0;i<nums.length;i++){
            if(check(nums,nums[i])){
                return nums[i];
            }
        }
        return -1;
    }
    static boolean check ( int [] nums , int n){
        int val = nums.length/2;
        int count = 0;
        for(int i = 0;i<nums.length;i++){
            if(n == nums[i]){
                count++;
            }
        }
        if(count > val){
            return true;
        }
        return false;
    }
}
