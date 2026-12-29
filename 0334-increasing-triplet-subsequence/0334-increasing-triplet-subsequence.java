class Solution {
    public boolean increasingTriplet(int[] arr) {
        int n = arr.length;
        if(n < 3){
            return false;
        }
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        
        int firstOfSecond = 0;
        
        for(int num : arr){
            
            if(num <= first){
                first = num;
            } else if( num <= second){
                second = num;
                firstOfSecond = first; 
            }else{
                return true;
            }
        }
        return false;
    }
}
