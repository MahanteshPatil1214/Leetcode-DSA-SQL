class Solution {
    private int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra != rb) parent[ra] = rb;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        // 1. Build connected components
        for (List<Integer> p : pairs) {
            union(p.get(0), p.get(1));
        }

        // 2. Collect characters of each component in a min-heap
        PriorityQueue<Character>[] heaps = new PriorityQueue[n];
        for (int i = 0; i < n; i++) {
            int root = find(i);
            if (heaps[root] == null) heaps[root] = new PriorityQueue<>();
            heaps[root].add(s.charAt(i));
        }

        // 3. Rebuild the string: at each index, take the smallest char of its component
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(heaps[find(i)].poll());
        }
        return sb.toString();
    }
}