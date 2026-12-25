package Daily;

import java.util.HashSet;

public class Bulb_Switcher_672 {

    class Solution {
        public int flipLights(int n, int p) {
            HashSet<String> states = new HashSet<>();

            for (int mask = 0; mask < 16; mask++) {
                int buttonsUsed = Integer.bitCount(mask);

                if (buttonsUsed > p || (p - buttonsUsed) % 2 != 0) {
                    continue;
                }

                StringBuilder state = new StringBuilder();

                for (int bulb = 1; bulb <= Math.min(n, 6); bulb++) {
                    int light = 1;

                    if ((mask & 1) != 0) {
                        light ^= 1;
                    }

                    if ((mask & 2) != 0 && bulb % 2 == 0) {
                        light ^= 1;
                    }

                    if ((mask & 4) != 0 && bulb % 2 == 1) {
                        light ^= 1;
                    }

                    if ((mask & 8) != 0 && bulb % 3 == 1) {
                        light ^= 1;
                    }

                    state.append(light);
                }

                states.add(state.toString());
            }

            return states.size();
        }
    }

    public static void main(String[] args) {
    }
}