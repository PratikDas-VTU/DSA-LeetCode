class Solution {
    public int mySqrt(int x) {

        if( x< 2) return x;
        int start = 1;
        int end = x/2;
        // if ( x == 0 ) return 0;
        // if( x == 1 ) return 1;
        int ans = 0;
        while ( start <= end){
            // if ( (long) start*start == x) return start;
            // start++;
            // if((long) start*start > x) break;
            int mid = start + (end - start) / 2;
            if((long) mid * mid <= x) {
                ans = mid;
                start = mid+1;
            } else end = mid-1;
        }
        // return start - 1;
        return ans;
    }
}
