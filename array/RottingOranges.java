package array;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author sarvo on 3/7/21.
 */
public class RottingOranges {

    public class Point {
        int x;
        int y;

        public Point(int a, int b) {
            x = a;
            y = b;
        }
    }

    public int orangesRotting(int[][] grid) {
        int freshCount = 0;
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<Point> rotten = new LinkedList<>();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) {
                    freshCount++;
                }
                if (grid[i][j] == 2) {
                    rotten.offer(new Point(i, j));
                }
            }
        }

        int time = 0;
        while (!rotten.isEmpty() && freshCount > 0) {
            int size = rotten.size();

            while (size > 0) {
                Point r = rotten.poll();

                if (r.x > 0 && grid[r.x - 1][r.y] == 1) {
                    grid[r.x - 1][r.y] = 2;
                    freshCount--;
                    rotten.offer(new Point(r.x - 1, r.y));
                }

                if (r.y > 0 && grid[r.x][r.y - 1] == 1) {
                    grid[r.x][r.y - 1] = 2;
                    freshCount--;
                    rotten.offer(new Point(r.x, r.y - 1));
                }

                if (r.x < rows - 1 && grid[r.x + 1][r.y] == 1) {
                    grid[r.x + 1][r.y] = 2;
                    freshCount--;
                    rotten.offer(new Point(r.x + 1, r.y));
                }

                if (r.y < cols - 1 && grid[r.x][r.y + 1] == 1) {
                    grid[r.x][r.y + 1] = 2;
                    freshCount--;
                    rotten.offer(new Point(r.x, r.y + 1));
                }

                size--;
            }

            time++;
        }

        return freshCount == 0 ? time : -1;
    }
}
