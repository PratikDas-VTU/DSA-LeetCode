class Solution {
    public int percentageLetter(String s, char letter) {
        double count = 0;
        int l = s.length();

        for(int i = 0;i<l;i++){
            if(s.charAt(i) == letter){
                count++;
            }
        }
        return (int) (count/l*100);
    }
}
