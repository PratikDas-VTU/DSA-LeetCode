import java.util.*;
class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int count = 0;
        
        // for(int i = 0;i<arr1.length;i++){
        //     boolean diff = false;
        //     for(int j = 0;j<arr2.length;j++){
        //         int s = Math.abs(arr1[i] - arr2[j]);
        //         if( s <= d ) diff = true;
        //     }
        //     if( !diff ) count++;
        // }
        for(int n : arr1){
            if(isValid(arr2,n,d)) count++;
        }
        return count;
    }

    static boolean isValid(int[] arr, int n , int d){
        for(int e : arr ){
            if( Math.abs(n - e) <= d) return false;
        }
        return true;
    } 
    
}
