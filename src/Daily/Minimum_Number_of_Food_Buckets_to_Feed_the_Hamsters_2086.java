package Daily;

public class Minimum_Number_of_Food_Buckets_to_Feed_the_Hamsters_2086 {
    class Solution {
        public int minimumBuckets(String hamsters) {
            int n = hamsters.length();
            char[] s = hamsters.toCharArray();
            int ans = 0;
            for (int i = 0; i < n; i++) {
                if (s[i] == 'H') {
                    if ((i > 0 && s[i - 1] == 'B') || (i + 1 < n && s[i + 1] == 'B')) {
                        continue;
                    }
                    if (i + 1 < n && s[i + 1] == '.') {
                        s[i + 1] = 'B';
                        ans++;
                    } else if (i > 0 && s[i - 1] == '.') {
                        s[i - 1] = 'B';
                        ans++;
                    } else {
                        return -1;
                    }
                }
            }
            return ans;
        }
    }

    public static void main(String[] args) {

    }
}
