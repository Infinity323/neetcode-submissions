class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> rowMap = new HashMap<>();
        Map<Integer, Set<Character>> columnMap = new HashMap<>();
        Map<Integer, Set<Character>> squareMap = new HashMap<>();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == '.')
                continue;
                if (!rowMap.computeIfAbsent(i, x -> new HashSet<>()).add(board[i][j])) {
                    return false;
                }
                if (!columnMap.computeIfAbsent(j, x -> new HashSet<>()).add(board[i][j])) {
                    return false;
                }
                if (!squareMap.computeIfAbsent((i / 3) * 3 + j / 3, x -> new HashSet<>()).add(board[i][j])) {
                    return false;
                }
            }
        }
        return true;
    }
}
