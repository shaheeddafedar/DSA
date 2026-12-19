package DSA_180.recursion_and_backtracking.backtracking;

public class wordSearch {
    public static void main(String[] args) {
        
    }
     public boolean exist(char[][] board, String word) {

        int m = board.length;
        int n = board[0].length;
        
        
        // Try every cell as a starting point
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, String word,
                        int i, int j, int index) {

        // 1. All characters matched
        if (index == word.length()) {
            return true;
        }

        // 2. Check boundaries
        if (i < 0 || j < 0 ||
            i >= board.length || j >= board[0].length) {
            return false;
        }

        // 3. Check whether character matches
        if (board[i][j] != word.charAt(index)) {
            return false;
        }

        // 4. Mark current cell as visited
        char temp = board[i][j];
        board[i][j] = '#';

        // 5. Explore all four directions
        boolean found =
            dfs(board, word, i + 1, j, index + 1) || // Down
            dfs(board, word, i - 1, j, index + 1) || // Up
            dfs(board, word, i, j + 1, index + 1) || // Right
            dfs(board, word, i, j - 1, index + 1);   // Left

        // 6. Backtracking: restore original character
        board[i][j] = temp;

        return found;
    }
    
}
// Time :O(N*M*4*3^L-1);
// N = Number of rows.
// M = Number of columns.
// L = Length of the given word.
// 4 = Four possible directions (up, down, left, right).
// 3 = After the first move, only 3 directions are possible because we cannot revisit the previous cell.
// Space :O(L)
// Maximum recursion depth is equal to the word length L.

