class Solution {

    private boolean isConsecutive(char a, char b) {
        return Math.abs(a - b) == 1 ||
               (a == 'a' && b == 'z') ||
               (a == 'z' && b == 'a');
    }

    public String resultingString(String s) {

        StringBuilder st = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (st.length() > 0 &&
                isConsecutive(st.charAt(st.length() - 1), ch)) {

                st.deleteCharAt(st.length() - 1);
            } else {
                st.append(ch);
            }
        }

        return st.toString();
    }
}
