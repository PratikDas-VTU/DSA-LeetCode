class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        int start = 0;
        int end = numbers.length-1;

        // for(int i = 0; i < n ; i++){
        //     boolean result = false;
        //     for(int j = i+1;j<n;j++){
        //         if((numbers[i] + numbers[j]) == target){
        //             index[0] = i+1;
        //             index[1] = j+1;
        //             result = true;
        //             break;
        //         } 
        //     }
        //     if(result) {
        //             break;
        //         }
        // }
        while(start < end){
            int sum = numbers[start] + numbers[end];

            if(sum == target) {
                return new int[] {start+1,end+1};
            } else if( sum > target){
                end--;
            } else {
                start++;
            }
        }
        return new int[] {-1,-1};
    }
}
