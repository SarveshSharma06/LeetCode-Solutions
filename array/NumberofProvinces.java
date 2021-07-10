package array;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author sarvo on 3/6/21.
 */
public class NumberofProvinces {

    public int findCircleNum(int[][] isConnected) {

        int[] visited = new int[isConnected.length];
        int count = 0;

        Queue<Integer> queue = new LinkedList<>();

        for (int currRow = 0; currRow < isConnected.length; currRow++) {
            if (visited[currRow] == 0) {
                queue.add(currRow);

                while (!queue.isEmpty()) {
                    int currRowVal = queue.remove();
                    visited[currRowVal] = 1;

                    for (int j = 0; j < isConnected.length; j++) {
                        if (isConnected[currRowVal][j] == 1 && visited[j] == 0) {
                            queue.add(j);
                        }
                    }
                }
                count++;
            }
        }
        return count;
    }
}
