class Solution {
    public String freqAlphabets(String s) {
        StringBuilder sb = new StringBuilder();
        int i = s.length() - 1;
        while (i >= 0) {
            
            if (s.charAt(i) == '#') {
                int digit = (s.charAt(i - 1) - '0') + 10 * (s.charAt(i - 2) - '0');
                char c = (char) ('a' + digit - 1);
                sb.append(c);
                i-=3;
            }else{
                int digit = s.charAt(i) - '0';
                char c = (char) ('a' + digit - 1);
                sb.append(c);
                i--;
            }
        }
        return sb.reverse().toString();
    }
}
