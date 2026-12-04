package Daily;

import java.util.stream.IntStream;

public class First_Matching_Character_From_Both_Ends_3884 {
    class Solution {
        public int firstMatchingIndex(String s) {
            return IntStream.rangeClosed(0, s.length() / 2).filter(i -> s.charAt(i) == s.charAt(s.length() - i - 1)).findFirst().orElse(-1);
        }
    }

    public static void main(String[] args) {

    }
}
