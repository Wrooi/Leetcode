package Daily;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class Kth_Distinct_String_in_an_Array_2053 {
    class Solution {
        public String kthDistinct(String[] arr, int k) {
            Map<String, Long> count = Arrays.stream(arr)
                    .collect(Collectors.groupingBy(
                            s -> s,
                            Collectors.counting()
                    ));

            return Arrays.stream(arr)
                    .filter(s -> count.get(s) == 1L)
                    .skip(k - 1L)
                    .findFirst()
                    .orElse("");
        }
    }
}