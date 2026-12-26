package Daily;

import java.util.BitSet;
import java.util.List;

public class Bulb_Switcher_3842 {
    class Solution {
        public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
            BitSet mask = new BitSet(101);

            for (int bulb : bulbs) {
                mask.flip(bulb);
            }

            return mask.stream()
                    .boxed()
                    .toList();
        }
    }
}