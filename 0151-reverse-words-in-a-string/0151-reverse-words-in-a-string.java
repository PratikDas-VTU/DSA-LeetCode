class Solution {
    public String reverseWords(String s) {

        StringBuffer sb = new StringBuffer();

        int end = s.length();

        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == ' ') {
                if (i + 1 == end) {
                    end = i;
                    continue;
                }
                for (int j = i + 1; j < end; j++) {
                    sb.append(s.charAt(j));
                }
                sb.append(" ");
                end = i;
            }
        }
        if (end > 0) {
            for (int i = 0; i < end; i++) {
                sb.append(s.charAt(i));
            }
        }

        return sb.toString().trim();
    }
}
