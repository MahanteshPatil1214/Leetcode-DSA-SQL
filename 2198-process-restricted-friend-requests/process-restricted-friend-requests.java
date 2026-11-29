class Solution {
    int[] parent;

    int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression
            x = parent[x];
        }
        return x;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        boolean[] result = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int pu = find(requests[j][0]);
            int pv = find(requests[j][1]);

            if (pu == pv) {          // already friends (directly or indirectly)
                result[j] = true;
                continue;
            }

            boolean ok = true;
            for (int[] r : restrictions) {
                int px = find(r[0]);
                int py = find(r[1]);
                // merging pu and pv would join x and y
                if ((px == pu && py == pv) || (px == pv && py == pu)) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                parent[pu] = pv;     // union
                result[j] = true;
            }
        }
        return result;
    }
}