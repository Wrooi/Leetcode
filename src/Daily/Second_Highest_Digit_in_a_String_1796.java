package Daily;

public class Second_Highest_Digit_in_a_String_1796 {
    class Solution {
        public int secondHighest(String s) {
            boolean seen = false;

            for (char d : "9876543210".toCharArray()) {
                if (s.indexOf(d) >= 0) {
                    if (seen) {
                        return d - '0';
                    }
                    seen = true;
                }
            }

            return -1;
        }
    }
}
