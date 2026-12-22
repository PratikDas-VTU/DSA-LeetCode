class Solution {
    public int maxProfit(int[] prices) {
        int diff = 0;

        int start = 0;
        int end = 1;

        while(end < prices.length) {

            if(prices[end] > prices[start]) {
                diff = Math.max(diff, prices[end] - prices[start]);
            }
            else {
                start = end;
            }

            end++;
        }
        return diff;
    }
}
