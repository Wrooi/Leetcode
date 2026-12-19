package Daily;

public class Check_If_String_Is_a_Prefix_of_Array_1961 {
    class Solution {
        public boolean isPrefixString(String s, String[] words) {
            int i = 0;
            for (String word : words) {
                if (!s.startsWith(word, i))
                    return false;
                i += word.length();
                if (i == s.length())
                    return true;
            }

            return false;
        }
    }

    public static void main(String[] args) {

    }
}
