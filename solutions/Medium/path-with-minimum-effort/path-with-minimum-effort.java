class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        int[][] effort = new int[m][n];
        for (int[] row : effort) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            Comparator.comparingInt(state -> state[0])
        );
        effort[0][0] = 0;
        minHeap.offer(new int[] {0, 0, 0});

        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, 1, 0, -1};

        int currentEffort = 0;
        while (!minHeap.isEmpty()) {
            int[] state = minHeap.poll();
            currentEffort = state[0];
            int row = state[1];
            int col = state[2];

            if (currentEffort != effort[row][col]) {
                continue;
            }

            if (row == m - 1 && col == n - 1) {
                return currentEffort;
            }

            for (int i = 0; i < 4; i++) {
                int nextRow = row + dRow[i];
                int nextCol = col + dCol[i];

                if (nextRow < 0 || nextRow >= m || nextCol < 0 || nextCol >= n) {
                    continue;
                }
                int edgeEffort = Math.abs(heights[row][col] - heights[nextRow][nextCol]);
                int candidate = Math.max(currentEffort, edgeEffort);

                if (candidate < effort[nextRow][nextCol]) {
                    effort[nextRow][nextCol] = candidate;
                    minHeap.offer(new int[] {candidate, nextRow, nextCol});
                }
            }
        }
        return currentEffort;
    }
}