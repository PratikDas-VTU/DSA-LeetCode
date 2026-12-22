class Solution {
    public double extremumRatioSum(int[] nums) {
        return solve(nums, 0, nums.length - 1);
    }

    private double solve(int[] nums, int l, int r) {
        if (l == r) return 1.0;

        int mid = l + (r - l) / 2;

        double ans = solve(nums, l, mid)
                   + solve(nums, mid + 1, r);

        int m = r - mid;

        int[] maxR = new int[m];
        int[] minR = new int[m];

        double[] prefixMax = new double[m + 1];
        double[] prefixInv = new double[m + 1];
        double[] prefixRatio = new double[m + 1];

        int mx = 0;
        int mn = Integer.MAX_VALUE;

        for (int j = 0; j < m; j++) {
            int x = nums[mid + 1 + j];

            mx = Math.max(mx, x);
            mn = Math.min(mn, x);

            maxR[j] = mx;
            minR[j] = mn;

            prefixMax[j + 1] = prefixMax[j] + mx;
            prefixInv[j + 1] = prefixInv[j] + 1.0 / mn;
            prefixRatio[j + 1] =
                prefixRatio[j] + (double) mx / mn;
        }

        mx = 0;
        mn = Integer.MAX_VALUE;

        int p = -1;
        int q = -1;

        for (int i = mid; i >= l; i--) {
            mx = Math.max(mx, nums[i]);
            mn = Math.min(mn, nums[i]);

            while (p + 1 < m && maxR[p + 1] <= mx) {
                p++;
            }

            while (q + 1 < m && minR[q + 1] >= mn) {
                q++;
            }

            int first = Math.min(p, q);
            int last = Math.max(p, q);

            ans += (first + 1) * (double) mx / mn;

            if (p < q) {
                ans += (prefixMax[q + 1] - prefixMax[p + 1]) / mn;
            } else {
                ans += mx * (prefixInv[p + 1] - prefixInv[q + 1]);
            }

            ans += prefixRatio[m] - prefixRatio[last + 1];
        }

        return ans;
    }
}
