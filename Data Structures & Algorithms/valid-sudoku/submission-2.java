class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            Set<Character> rowChars = new HashSet<>();
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] != '.' && !rowChars.add(board[i][j])) {
                    return false;
                }
            }
        }
        for (int i = 0; i < board.length; i++) {
            Set<Character> colChars = new HashSet<>();
            for (int j = 0; j < board[0].length; j++) {
                if (board[j][i] != '.' && !colChars.add(board[j][i])) {
                    return false;
                }
            }
        }
        for (int i = 0; i < 9; i++) {
            Set<Character> boxChars = new HashSet<>();
            for (int j = 0; j < 3; j++) {
                int row = j + 3 * (i / 3);
                for (int k = 0; k < 3; k++) {
                    int col = k + (3 * (i % 3));
                    if (board[row][col] != '.' && !boxChars.add(board[row][col])) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
