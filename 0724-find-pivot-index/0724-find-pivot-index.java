class Solution {
    public int pivotIndex(int[] nums) {

        int Tsum = 0;
        for(int i = 0;i<nums.length;i++){
            Tsum += nums[i];
        }
        int Lsum = 0;
        
        for(int i = 0;i<nums.length;i++){
            
            int Rsum = Tsum - Lsum - nums[i];
            
            if(Rsum == Lsum) {
                return i;
            } 
            Lsum += nums[i];
            
        }
        return -1;
    }
}
