class Solution {
    public boolean checkIfExist(int[] arr) {
        for(int i = 0;i<arr.length;i++){
            if(check(arr,arr[i], i)){
                return true;
            }
        }
        return false;
    }

    static boolean check(int [] arr, int n, int j){
        for(int i = 0;i<arr.length;i++){
            if(i == j){
                continue;
            }else if(2*n == arr[i]){
                return true;
            }
        }
        return false;
    }
}
