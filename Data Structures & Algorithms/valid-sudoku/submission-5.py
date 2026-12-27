class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        row_sets = [set() for _ in range(9)]
        col_sets = [set() for _ in range(9)]
        square_sets = [set() for _ in range(9)]

        for i in range(9):
            for j in range(9):
                current = board[i][j]
                if current == ".":
                    continue
                if current in row_sets[i]:
                    return False
                row_sets[i].add(current)
                if current in col_sets[j]:
                    return False
                col_sets[j].add(current)
                if current in square_sets[(i // 3) * 3 + (j // 3)]:
                    return False
                square_sets[(i // 3) * 3 + (j // 3)].add(current)
        
        return True