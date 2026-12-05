class Solution {
    public int removeDuplicates(int[] nums) {

        int j = 1;
        int previous = nums[0];

        for(int i = 1;i<nums.length;i++){
            if(previous!=nums[i]){
                nums[j] = nums[i];
                previous = nums[i];
                j++;
            }
        }
        return j;
    }
}
