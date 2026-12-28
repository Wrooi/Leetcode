package Daily;

public class Minimum_Lights_To_Illuminate_A_Road_3964 {
    class Solution {
        public int minLights(int[] lights) {
            int n = lights.length;
            int[] diff = new int[n + 1];

            // Record the coverage of existing lights.
            for (int i = 0; i < n; i++) {
                if (lights[i] > 0) {
                    int left = Math.max(0, i - lights[i]);
                    int right = Math.min(n - 1, i + lights[i]);

                    diff[left]++;
                    diff[right + 1]--;
                }
            }

            int answer = 0;
            int coverage = 0;

            for (int i = 0; i < n; i++) {
                coverage += diff[i];

                if (coverage == 0) {
                    // Install a new bulb at the first uncovered position.
                    answer++;
                    coverage++;

                    // The new bulb covers positions i and i + 1.
                    int right = Math.min(n - 1, i + 2);
                    diff[right + 1]--;
                }
            }

            return answer;
        }
    }
}