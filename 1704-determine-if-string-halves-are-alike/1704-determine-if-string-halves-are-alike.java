class Solution {
    public boolean halvesAreAlike(String s) {
        int leftCount = 0;

        for(int i = 0;i<s.length()/2;i++){
            char ch = s.toLowerCase().charAt(i);
            if(ch == 'a' ||ch == 'e' ||ch == 'i' ||ch == 'o' ||ch == 'u'){
                leftCount++;
            }
        }
        int rightCount = 0;

        for(int i = s.length()/2;i<s.length();i++){
            char ch = s.toLowerCase().charAt(i);
            if(ch == 'a' ||ch == 'e' ||ch == 'i' ||ch == 'o' ||ch == 'u'){
                rightCount++;
            }
        }
        return leftCount == rightCount;
    }
}
