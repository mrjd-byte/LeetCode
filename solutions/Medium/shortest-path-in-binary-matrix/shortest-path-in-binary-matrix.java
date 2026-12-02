class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        int[][] distance = new int[m][n];

        for (int[] row : distance) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        int[] dRow = {-1, 0, 1, 0, 1, -1, -1, 1};
        int[] dCol = {0, 1, 0, -1, 1, 1, -1, -1};

        distance[0][0] = 1;
        q.offer(new int[]{0, 0, 1}); // {row, col, distance}

        if (grid[0][0] == 1 || grid[m - 1][n - 1] == 1) {
            return -1;
        }

        while(!q.isEmpty()) {
            int[] cell = q.poll();
            int row = cell[0];
            int col = cell[1];
            int curDistance = cell[2];

            if (row == m - 1 && col == n - 1) {
                return curDistance;
            }

            for (int dir = 0; dir < 8; dir++) {
                int nextRow = row + dRow[dir];
                int nextCol = col + dCol[dir];

                if (nextRow >= 0 && nextRow < m && nextCol >= 0 && nextCol < n && grid[nextRow][nextCol] == 0 && distance[nextRow][nextCol] == Integer.MAX_VALUE) {
                    distance[nextRow][nextCol] = curDistance + 1;
                    q.add(new int[]{nextRow, nextCol, distance[nextRow][nextCol]});
                }
            }
        }
        return -1;
    }
}