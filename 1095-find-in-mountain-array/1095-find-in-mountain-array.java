/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {

        // int peak = peakIndexInMountainArray(mountainArr);
        int l = mountainArr.length();
        int peak = peakIndexInMountainArray(mountainArr,l);

        int firstTry = OrderAgnostic(mountainArr, target, 0, peak, true);

        if(firstTry != -1) return firstTry;

        return OrderAgnostic(mountainArr, target, peak + 1, l - 1, false);
    }
    static int peakIndexInMountainArray(MountainArray arr, int l) {
        
        int start = 0;
        int end = l - 1;

        while (start < end ){
            int mid = start + (end - start) / 2;

            if(arr.get(mid) > arr.get(mid + 1)) {
                end = mid;
            } else start = mid + 1;
            
        }
        return start;
    }
    static int OrderAgnostic(MountainArray arr, int target,
                         int s, int e, boolean isAsc) {

    while(s <= e) {

        int mid = s + (e - s) / 2;

        int middleValue = arr.get(mid);

        if(middleValue == target) return mid;

        if(isAsc) {

            if(target > middleValue) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }

        } else {

            if(target < middleValue) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }
    }

    return -1;
}

}
