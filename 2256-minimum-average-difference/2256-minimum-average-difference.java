class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int answer = 0;
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);

            long rightSum = totalSum - leftSum;

            long rightAvg;
            if (i == n - 1) {
                rightAvg = 0;
            } else {
                rightAvg = rightSum / (n - i - 1);
            }
            long result = Math.abs(leftAvg - rightAvg);
            if (result < minDiff) {
                minDiff = result;
                answer = i;
            }
        }
        return answer;
    }
}
