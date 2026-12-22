class Solution {
    public long extremumRatioSum(int[] nums) {
        long sum = 0;
        long count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                count++;
            } else {
                count = 1;
            }

            sum += count;
        }

        return sum;
    }
}
