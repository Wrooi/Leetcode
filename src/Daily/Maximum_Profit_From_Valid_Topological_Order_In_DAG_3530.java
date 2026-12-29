package Daily;

import java.util.Arrays;

public class Maximum_Profit_From_Valid_Topological_Order_In_DAG_3530 {
    class Solution {
        public int maxProfit(int n, int[][] edges, int[] score) {
            int[] prerequisites = new int[n];

            for (int[] edge : edges) {
                prerequisites[edge[1]] |= 1 << edge[0];
            }

            int totalMasks = 1 << n;
            int[] dp = new int[totalMasks];
            Arrays.fill(dp, -1);

            dp[0] = 0;

            for (int mask = 0; mask < totalMasks; mask++) {
                if (dp[mask] < 0) {
                    continue;
                }

                int position = Integer.bitCount(mask) + 1;

                for (int node = 0; node < n; node++) {
                    boolean notProcessed = (mask & (1 << node)) == 0;
                    boolean prerequisitesMet =
                            (prerequisites[node] & mask) == prerequisites[node];

                    if (notProcessed && prerequisitesMet) {
                        int nextMask = mask | (1 << node);

                        dp[nextMask] = Math.max(
                                dp[nextMask],
                                dp[mask] + score[node] * position
                        );
                    }
                }
            }

            return dp[totalMasks - 1];
        }
    }
}