import java.util.*;

class Solution {
    public long findPermutationDifference(String s, String t) {
        List<Integer>[] pos = new ArrayList[26];

        for (int i = 0; i < 26; i++) {
            pos[i] = new ArrayList<>();
        }

        for (int i = 0; i < t.length(); i++) {
            pos[t.charAt(i) - 'a'].add(i);
        }

        int[] idx = new int[26];
        long ans = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            int j = pos[c].get(idx[c]);

            ans += Math.abs(i - j);
            idx[c]++;
        }

        return ans;
    }
}
