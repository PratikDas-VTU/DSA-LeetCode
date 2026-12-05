class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] newArray = new int[nums.length];
        int i = 0;
        int j = 0;
        while( i < n ){
            newArray[j] = nums[i];
            newArray[j+1] = nums[n+i];

            i++;
            j=j+2;
        }
        return newArray;
    }
}
