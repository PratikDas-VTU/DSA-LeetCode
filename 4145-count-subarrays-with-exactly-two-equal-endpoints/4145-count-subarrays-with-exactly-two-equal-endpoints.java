class Solution {
    public int countSubarrays(int[] nums) {
        int count = 0;
        HashSet<Integer> set = new HashSet<>();
        int i = 0;

        while (i < nums.length) {
            if (set.contains(nums[i])) {
                count++;
            } else {
                set.add(nums[i]);
            }
            i++;
        }
        return count;
    }
}
