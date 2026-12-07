class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int left = 0;
        int right = nums.length-1;
        while(left < right){
            if(nums[left]%2 > nums[right]%2){
                swap(nums,left,right);
            }
            if(nums[left] % 2 == 0){
                left++;
            }
            if(nums[right] %2 == 1){
                right--;
            }
        }
        return nums;
    }
    static void swap(int [] arr, int first,int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp ;
    }
}
