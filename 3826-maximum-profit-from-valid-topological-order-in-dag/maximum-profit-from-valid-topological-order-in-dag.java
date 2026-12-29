import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // pre[v] stores a bitmask of all prerequisite nodes u where u -> v
        int[] pre = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            pre[v] |= (1 << u);
        }

        int maxMask = 1 << n;
        int[] dp = new int[maxMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        // Iterate through all subsets of processed nodes
        for (int mask = 0; mask < maxMask; mask++) {
            if (dp[mask] == -1) {
                continue; // Unreachable state
            }

            // 1-based position of the next node to be placed
            int pos = Integer.bitCount(mask) + 1;

            // Try placing each unvisited node v next
            for (int v = 0; v < n; v++) {
                // Skip if node v is already in the current mask
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                // Check if all prerequisites of v are already in mask
                if ((mask & pre[v]) == pre[v]) {
                    int nextMask = mask | (1 << v);
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + pos * score[v]);
                }
            }
        }

        return dp[maxMask - 1];
    }
}
