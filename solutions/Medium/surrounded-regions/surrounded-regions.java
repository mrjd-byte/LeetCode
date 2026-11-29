class Solution {
    private void dfs(char[][] board, boolean[][] vis, int m, int n, int i, int j) {
        if (i < 0 || i >= m || j < 0 || j >= n || board[i][j] == 'X' || vis[i][j] == true) {
            return;
        }

        vis[i][j] = true;

        dfs(board, vis, m, n, i - 1, j);
        dfs(board, vis, m, n, i + 1, j);
        dfs(board, vis, m, n, i, j - 1);
        dfs(board, vis, m, n, i, j + 1);
    }
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        boolean[][] vis = new boolean[m][n];

        //first and last column
        for (int i = 0; i < m; i++) {
            if (board[i][0] == 'O' && vis[i][0] == false) {
                dfs(board, vis, m, n, i, 0);
            }
            if (board[i][n - 1] == 'O' && vis[i][n - 1] == false) {
                dfs(board, vis, m, n, i, n - 1);
            }
        }
        // 2.first and last rows
        for (int j = 0; j < n; j++) {
            if (board[0][j] == 'O' && vis[0][j] == false) {
                dfs(board, vis, m, n, 0, j);
            }
            if (board[m - 1][j] == 'O' && vis[m - 1][j] == false) {
                dfs(board, vis, m, n, m - 1, j);
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O' && vis[i][j] == false) {
                    board[i][j] = 'X';
                }
            }
        }
    }
}