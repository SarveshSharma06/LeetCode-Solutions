package array;

/**
 * @author sarvo on 2/16/21.
 *
 * Given an m x n board and a word, find if the word exists in the grid.
 *
 * The word can be constructed from letters of sequentially adjacent cells,
 * where "adjacent" cells are horizontally or vertically neighboring. The same letter cell may not be used more than once.
 */
public class WordSearch {

    public static void main(String[] args) {
        char[][]board = {{'A','B','C','E'},{'S','F','C','S'},{'A','D','E','E'}};
        System.out.println(exist(board, "SEE"));
    }

    public static boolean exist(char[][] board, String word) {
        if (board.length == 0 || word == null || word.length() == 0) {
            return false;
        }

        int rows = board.length, cols = board[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean dfs(char[][] board, String word, int rowIdx, int colIdx, int wordIdx) {

        if (rowIdx < 0 || colIdx >= board[0].length || rowIdx >= board.length || colIdx < 0) {
            return false;
        }

        if (board[rowIdx][colIdx] == word.charAt(wordIdx)) {

            char temp = board[rowIdx][colIdx];
            board[rowIdx][colIdx] = '#';

            if (word.length() - 1 == wordIdx) {
                return true;
            } else if (dfs(board, word, rowIdx + 1, colIdx, wordIdx + 1)
                    || dfs(board, word, rowIdx - 1, colIdx, wordIdx + 1)
                    || dfs(board, word, rowIdx, colIdx + 1, wordIdx + 1)
                    || dfs(board, word, rowIdx, colIdx - 1, wordIdx + 1)) {
                return true;
            }

            board[rowIdx][colIdx] = temp;
        }

        return false;
    }
}
