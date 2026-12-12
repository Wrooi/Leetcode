package Daily;

import java.util.stream.IntStream;

public class Maximum_Product_of_Three_Elements_After_One_Replacement_3732 {
    class Solution {
        public long maxProduct(int[] nums) {
            return IntStream.of(nums).map(Math::abs).sorted().skip(nums.length - 2)
                    .asLongStream().reduce(100_000, (p, x) -> p * x);
        }
    }

    public static void main(String[] args) {

    }
}
