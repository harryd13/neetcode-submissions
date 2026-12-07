class Solution {
    List<List<String>> ans = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];

        // Initialize empty board
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        solve(0, board);
        return ans;
    }

    public void solve(int row, char[][] board) {
        int n = board.length;

        // Base condition - all queens are placed
        if (row == n) {
            List<String> temp = new ArrayList<>();

            // Take snapshot of current board
            for (int i = 0; i < n; i++) {
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }

        // Explore all possible columns
        for (int col = 0; col < n; col++) {

            if (!isSafe(row, col, board)) continue;

            // Pick
            board[row][col] = 'Q';

            // Solve remaining rows
            solve(row + 1, board);

            // Backtrack
            board[row][col] = '.';
        }
    }

    public boolean isSafe(int row, int col, char[][] board) {

        // 1. Vertically upwards
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q')
                return false;
        }

        // 2. Upper-left diagonal
        int i = row - 1;
        int j = col - 1;

        while (i >= 0 && j >= 0) {
            if (board[i][j] == 'Q')
                return false;

            i--;
            j--;
        }

        // 3. Upper-right diagonal
        i = row - 1;
        j = col + 1;

        while (i >= 0 && j < board[0].length) {
            if (board[i][j] == 'Q')
                return false;

            i--;
            j++;
        }

        return true;
    }
}
