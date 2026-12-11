package Daily;

public class Subsequence_After_One_Replacement_3983 {
    class Solution {
        public boolean canMakeSubsequence(String s, String t) {
            int i = 0, j = 0, n = s.length();
            for (int idx = 0; idx < t.length(); idx++) {
                char c = t.charAt(idx);
                j = Math.max(j + (j < n && c == s.charAt(j) ? 1 : 0), i + 1);
                i += (i < n && c == s.charAt(i)) ? 1 : 0;
            }
            return j >= n;
        }
    }

    public static void main(String[] args) {

    }
}
