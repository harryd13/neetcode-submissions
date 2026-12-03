class Solution {
    public boolean exist(char[][] board, String word) {
        // Try every cell as a starting point
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {

                if (solve(board, word, row, col, 0)) {
                    return true;
                }
            }
        }

        return false;
    }
    public boolean solve(char[][] board, String word,
                         int row, int col, int i) {

        // Base condition: entire word found
        if (i == word.length()) {
            return true;
        }

        // Invalid cell or character mismatch
        if (row < 0 || row >= board.length ||
            col < 0 || col >= board[0].length ||
            board[row][col] != word.charAt(i)) {
            return false;
        }

        // Pick: mark current cell as visited
        char temp = board[row][col];
        board[row][col] = '#';

        // Explore all four possible directions
        boolean found =
            solve(board, word, row - 1, col, i + 1) ||
            solve(board, word, row + 1, col, i + 1) ||
            solve(board, word, row, col - 1, i + 1) ||
            solve(board, word, row, col + 1, i + 1);

        // Backtrack: restore current cell
        board[row][col] = temp;

        return found;
    }
}
