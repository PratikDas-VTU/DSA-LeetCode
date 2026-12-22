class Solution {
    int[] nums, tree;
    int n;

    void build(int node, int l, int r) {
        if (l == r) {
            tree[node] = nums[l];
            return;
        }

        int mid = (l + r) / 2;
        build(node * 2, l, mid);
        build(node * 2 + 1, mid + 1, r);

        tree[node] = Math.max(
            tree[node * 2],
            tree[node * 2 + 1]
        );
    }

    int findLast(int node, int l, int r,
                 int ql, int qr, int val) {

        if (r < ql || l > qr || tree[node] < val)
            return -1;

        if (l == r)
            return l;

        int mid = (l + r) / 2;

        int res = findLast(
            node * 2 + 1, mid + 1, r,
            ql, qr, val
        );

        if (res != -1)
            return res;

        return findLast(
            node * 2, l, mid,
            ql, qr, val
        );
    }

    int findFirst(int node, int l, int r,
                  int ql, int qr, int val) {

        if (r < ql || l > qr || tree[node] < val)
            return -1;

        if (l == r)
            return l;

        int mid = (l + r) / 2;

        int res = findFirst(
            node * 2, l, mid,
            ql, qr, val
        );

        if (res != -1)
            return res;

        return findFirst(
            node * 2 + 1, mid + 1, r,
            ql, qr, val
        );
    }

    public long extremumRatioSum(int[] nums) {
        this.nums = nums;
        n = nums.length;

        tree = new int[4 * n];
        build(1, 0, n - 1);

        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];

        int top = -1;
        int maxValue = 0;

        for (int i = 0; i < n; i++) {
            while (top >= 0 &&
                   nums[stack[top]] >= nums[i]) {
                top--;
            }

            left[i] = top == -1 ? -1 : stack[top];
            stack[++top] = i;

            maxValue = Math.max(maxValue, nums[i]);
        }

        top = -1;

        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 &&
                   nums[stack[top]] >= nums[i]) {
                top--;
            }

            right[i] = top == -1 ? n : stack[top];
            stack[++top] = i;
        }

        int B = (int) Math.sqrt(maxValue);
        long ans = 0;

        for (int i = 0; i < n; i++) {
            int x = nums[i];
            int L = left[i];
            int R = right[i];

            long total = (long) (i - L) * (R - i);

            if (x <= B) {
                int len = R - i;

                int[] rightMax = new int[len];
                long[] prefix = new long[len + 1];

                int mx = 0;

                for (int j = 0; j < len; j++) {
                    mx = Math.max(mx, nums[i + j]);

                    rightMax[j] = mx;
                    prefix[j + 1] =
                        prefix[j] + mx / x;
                }

                int ptr = 0;
                mx = 0;

                for (int j = i; j > L; j--) {
                    mx = Math.max(mx, nums[j]);

                    while (ptr < len &&
                           rightMax[ptr] <= mx) {
                        ptr++;
                    }

                    ans += (long) ptr * (mx / x)
                           + prefix[len] - prefix[ptr];
                }

            } else {
                ans += total;

                for (long v = 2L * x;
                     v <= maxValue;
                     v += x) {

                    int threshold = (int) v;

                    int p = findLast(
                        1, 0, n - 1,
                        L + 1, i - 1, threshold
                    );

                    int q = findFirst(
                        1, 0, n - 1,
                        i + 1, R - 1, threshold
                    );

                    if (p == -1) p = L;
                    if (q == -1) q = R;

                    long good = total -
                        (long) (i - p) * (q - i);

                    if (good == 0)
                        break;

                    ans += good;
                }
            }
        }

        return ans;
    }
}
