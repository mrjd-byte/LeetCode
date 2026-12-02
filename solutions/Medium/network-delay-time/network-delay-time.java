class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int rows = times.length;
        int col = times[0].length;

        int[] weight = new int[n + 1];
        Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt( (state) -> state[1])); //u, v, w
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < n + 1; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] time : times) {
            adj.get(time[0]).add(new int[]{time[1], time[2]});
        }

        Arrays.fill(weight, Integer.MAX_VALUE);
        weight[k] = 0;
        minHeap.add(new int[]{k, 0});

        while (!minHeap.isEmpty()) {
            int[] cell = minHeap.poll();
            int u = cell[0];
            int w = cell[1];

            if (w != weight[u]) {
                continue;
            }
                    
            for (int[] network : adj.get(u)) {
                int v = network[0];
                int edgeWeight = network[1];

                if (weight[v] > weight[u] + edgeWeight) {
                    weight[v] = weight[u] + edgeWeight;
                    minHeap.add(new int[]{v, weight[v]});
                }
            }
        }
        int maxTime = Integer.MIN_VALUE;
        for (int i = 1; i < n + 1; i++) {
            if (weight[i] == Integer.MAX_VALUE) {
                return -1;
            }
            maxTime = Math.max(weight[i], maxTime);
        }
        return maxTime;
    }
}