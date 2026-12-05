class Solution {
    public int arrangeCoins(int n) {
        // int count = 0;
        // int k = 1;
        // long coins = 1;
        long start = 0;
        long end = n;
        

        // while(coins <= n){
        //     coins = (long) k * (k + 1) / 2;
        //     if(coins <= n){
        //         count++;
        //     }
        //     k++;
        // }
        // return count;

        while(start <= end){
            long mid = start + (end - start) /2;
            long sum = mid * (mid+1)/2;
            if(sum == n) return (int) mid;
            else if(sum < n) start = mid + 1;
            else end = mid - 1;
        }
        return (int) end;
    }
}
