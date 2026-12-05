class Solution {
    public int sumOfUnique(int[] nums) {
        int sum = 0;
        for(int i = 0; i<nums.length;i++){
            if(check(nums,nums[i],i)){
                continue;
            }else{
                sum += nums[i];
            }
        }
        return sum;
    }
    static boolean check(int [] arr, int n, int index) {
        for(int i = 0;i<arr.length;i++){
            if( i == index){
                continue;
            }else {
                if(arr[i] == n){
                    return true;
                }
            }
        }
        return false;
    }
}
