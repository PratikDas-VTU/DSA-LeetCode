class Solution {
    public int largestAltitude(int[] gain) {
        int [] altitudes = new int[gain.length+1];

        altitudes[0] = 0;
        int max = 0;

        for(int i = 1;i<= gain.length;i++){
            altitudes[i] = altitudes[i-1] + gain[i-1];
            if(altitudes[i] >= max) max = altitudes[i];
        } 
        
        return max;
    }
}
