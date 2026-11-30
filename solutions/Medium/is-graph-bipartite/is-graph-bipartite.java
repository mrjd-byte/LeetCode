class Solution {
    private boolean bfs(int node, int[] color, int[][] graph) {
        Queue <Integer> q = new LinkedList<>();
        q.offer(node);
        color[node] = 0;
        while (!q.isEmpty()) {
            int topNode = q.poll();

            for (int i = 0; i < graph[topNode].length; i++) {
                int neighbor = graph[topNode][i];

                if (color[neighbor] == -1) {
                    color[neighbor] = 1 - color[topNode];
                    q.offer(neighbor);
                } else if (color[neighbor] == color[topNode]) {
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length];
        Arrays.fill(color, -1);

        for (int i = 0; i < graph.length; i++) {
            if (color[i] == -1) {
                if (bfs(i, color, graph) == false) {
                    return false;
                }
            }
        }
        return true;
    }
}