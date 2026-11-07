class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        boolean[] cols = new boolean[n];
        boolean[] d1 = new boolean[2 * n]; 
        boolean[] d2 = new boolean[2 * n];

        solve(0, board, result, n, cols, d1, d2);
        return result;
    }

    private void solve(int row, char[][] board, List<List<String>> result, int n, 
                       boolean[] cols, boolean[] d1, boolean[] d2) {
        if (row == n) {
            result.add(construct(board));
            return;
        }

        for (int col = 0; col < n; col++) {
            int id1 = col - row + n;
            int id2 = col + row;
            if (cols[col] || d1[id1] || d2[id2]) {
                continue;
            }
            board[row][col] = 'Q';
            cols[col] = true;
            d1[id1] = true;
            d2[id2] = true;
            solve(row + 1, board, result, n, cols, d1, d2);
            cols[col] = false;
            d1[id1] = false;
            d2[id2] = false;
            board[row][col] = '.';
        }
    }
    private List<String> construct(char[][] board) {
        List<String> res = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            res.add(new String(board[i]));
        }
        return res;
    }
}