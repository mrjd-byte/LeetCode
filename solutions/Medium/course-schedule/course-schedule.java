class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //create adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] p : prerequisites) {
            adj.get(p[1]).add(p[0]);
        }

        //topological-sort logic
        int[] indegree = new int[numCourses];
        for (int node = 0; node < numCourses; node++) {
            for (int neighbor : adj.get(node)) {
                indegree[neighbor]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for (int node = 0; node < numCourses; node++) {
            if (indegree[node] == 0) {
                q.offer(node);
            }
        }

        int processed = 0;

        while (!q.isEmpty()) {
            int node = q.poll();
            processed++;

            for (int neighbor : adj.get(node)) {
                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    q.offer(neighbor);
                }
            }
        }
        return processed == numCourses;
    }
}