class Solution {
    public int specialArray(int[] nums) {
        
        int n = nums.length;
        int x = 1;
        for(int i = 0;i<n;i++){
            if(check(nums,x)){
                return x;
            }else{
                x++;
            }
        }
        return -1;
    }

    static boolean check ( int [] nums , int n){
        int count = 0;

        for(int i = 0;i<nums.length;i++){
            if( nums[i] >= n){
                count++;
            }
        }

        if(count == n){
            return true;
        }
        return false;
    }
}
