package Daily;

public class Replace_All_Digits_with_Characters_1844 {
    class Solution {
        public String replaceDigits(String s) {
            char[] a = s.toCharArray();
            for (int i = 1; i < a.length; i += 2)
                a[i] = (char) (a[i] + a[i - 1] - '0');
            return new String(a);
        }
    }

    public static void main(String[] args) {

    }
}
