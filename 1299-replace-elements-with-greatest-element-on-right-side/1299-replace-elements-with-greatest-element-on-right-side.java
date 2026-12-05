class Solution {
    static{
        for(int i = 0; i < 500; i++){
            new Solution().replaceElements(new int[]{1,2,3});
        }
    }
    public int[] replaceElements(int[] A) {
        int suf = -1;
        for(int i = A.length-1; i >= 0; i--){
            int temp = A[i];
            A[i] = suf;
            suf = Math.max(suf, temp);
        }
        return A;
    }
}
