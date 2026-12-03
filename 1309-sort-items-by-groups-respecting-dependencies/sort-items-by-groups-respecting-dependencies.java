class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Step 1: assign unique groups to ungrouped items
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = groupId++;
        }

        // Step 2: build graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[groupId];
        for (int i = 0; i < n; i++) itemGraph[i] = new ArrayList<>();
        for (int i = 0; i < groupId; i++) groupGraph[i] = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupId];

        for (int i = 0; i < n; i++) {
            for (int j : beforeItems.get(i)) {
                itemGraph[j].add(i);
                itemIndegree[i]++;
                if (group[j] != group[i]) {
                    groupGraph[group[j]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 3: topological sorts
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, groupId);

        if (itemOrder.isEmpty() || groupOrder.isEmpty()) return new int[0];

        // Step 4: bucket items by group, in item topological order
        Map<Integer, List<Integer>> groupToItems = new HashMap<>();
        for (int item : itemOrder) {
            groupToItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // Step 5: assemble the answer following group order
        int[] res = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : groupToItems.getOrDefault(g, Collections.emptyList())) {
                res[idx++] = item;
            }
        }
        return res;
    }

    private List<Integer> topoSort(List<Integer>[] graph, int[] indegree, int size) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            order.add(cur);
            for (int next : graph[cur]) {
                if (--indegree[next] == 0) queue.offer(next);
            }
        }
        return order.size() == size ? order : new ArrayList<>();
    }
}