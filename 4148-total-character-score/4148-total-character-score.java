class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] count = new int[26];
        int[] allowed = new int[26];

        for (int i = 0; i < chars.length(); i++) {
            allowed[chars.charAt(i) - 'a'] = limits[i];
        }

        int score = 0;

        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';

            if (count[index] < allowed[index]) {
                score++;
                count[index]++;
            }
        }

        return score;
    }
}
