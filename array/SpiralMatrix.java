package array;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * @author sarvo on 2/16/21.
 * <p>
 * Given an m x n matrix, return all elements of the matrix in spiral order.
 */
public class SpiralMatrix {

    public static void main(String[] args) {
        int[][] matrix = new int[][]{{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, {11, 12, 13,14,15,16, 17,18,19,20}};
        // int[][] matrix = new int[][]{{2,5,8}, {4,0,-1}};
        System.out.println(spiralOrder(matrix).toString());
    }

    public static List<Integer> spiralOrder(int[][] matrix) {
        if (matrix.length == 0) {
            return new ArrayList<>();
        }

        List<Integer> result = new LinkedList<>();
        int rows = matrix.length, cols = matrix[0].length;

        for (int i = 0, j = 0; i < rows && j < cols; i++, j++) {
            addValues(result, matrix, i, rows - i, j, cols - j);
        }


        return result;
    }

    public static void addValues(List<Integer> result, int[][] matrix,
                                 int startRow, int endRow, int startCol, int endCol) {
        for (int i = startCol; i < endCol && startRow < endRow; i++) {
            result.add(matrix[startRow][i]);
        }
        for (int i = startRow + 1; i < endRow && startCol < endCol; i++) {
            result.add(matrix[i][endCol - 1]);
        }
        for (int i = endCol - 2; i > startCol && startRow < endRow - 1; i--) {
            result.add(matrix[endRow - 1][i]);
        }
        for (int i = endRow - 1; i > startRow && startCol < endCol - 1; i--) {
            result.add(matrix[i][startCol]);
        }
    }
}
