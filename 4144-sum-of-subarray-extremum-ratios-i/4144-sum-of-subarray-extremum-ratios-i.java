class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double sum = 0;

        for(int i = 0;i<n;i++){
            int mn = nums[i];
            int mx = nums[i];
            for(int j = i;j<n;j++){
                mx = Math.max(mx,nums[j]);
                mn = Math.min(mn,nums[j]);
                sum += (double) mx/mn;
            }

            
        }
        return sum;
    }
}
