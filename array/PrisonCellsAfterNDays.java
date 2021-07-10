package array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * @author sarvo on 3/7/21.
 *
 * There are 8 prison cells in a row and each cell is either occupied or vacant.
 *
 * Each day, whether the cell is occupied or vacant changes according to the following rules:
 *
 * If a cell has two adjacent neighbors that are both occupied or both vacant, then the cell becomes occupied.
 * Otherwise, it becomes vacant.
 * Note that because the prison is a row, the first and the last cells in the row can't have two adjacent neighbors.
 *
 * You are given an integer array cells where cells[i] == 1 if the ith cell is occupied and cells[i] == 0 if the ith cell is vacant, and you are given an integer n.
 *
 * Return the state of the prison after n days (i.e., n such changes described above).
 *
 *
 *
 * Example 1:
 *
 * Input: cells = [0,1,0,1,1,0,0,1], n = 7
 * Output: [0,0,1,1,0,0,0,0]
 * Explanation: The following table summarizes the state of the prison on each day:
 * Day 0: [0, 1, 0, 1, 1, 0, 0, 1]
 * Day 1: [0, 1, 1, 0, 0, 0, 0, 0]
 * Day 2: [0, 0, 0, 0, 1, 1, 1, 0]
 * Day 3: [0, 1, 1, 0, 0, 1, 0, 0]
 * Day 4: [0, 0, 0, 0, 0, 1, 0, 0]
 * Day 5: [0, 1, 1, 1, 0, 1, 0, 0]
 * Day 6: [0, 0, 1, 0, 1, 1, 0, 0]
 * Day 7: [0, 0, 1, 1, 0, 0, 0, 0]
 *
 *
 * https://leetcode.com/problems/prison-cells-after-n-days/discuss/1081720/Java-O(N)%3A-Using-HashMaps-to-directly-get-to-the-answer-when-loop-is-found.
 * What this basically does is create two hashmaps,
 * one to generate the cells from a given day and the other to generate the day from cells.
 * While looping through the days, this data is generated.
 * During the iteration where we find a repeated state, we can instantly get the answer from the hashmap
 * using dayToCells.get(((N - 1) % dayToCells.size() -1) + 1);.
 *
 * The highest voted answer goes through the iterations and the second it finds a loop,
 * it still needs to iterate from 0 to N%cycle. Introducing the hashmap prevents the need for that second loop.
 */
public class PrisonCellsAfterNDays {

    public int[] prisonAfterNDays(int[] cells, int N) {

        boolean cycle = false;
        Map<String, Integer> cellsToDay = new HashMap<>();
        Map<Integer, int[]> dayToCells = new HashMap<>();

        for (int i = 0; i < N; i++) {

            // Change vacancy each iteration.
            int[] next = new int[cells.length];
            for (int j = 1; j < cells.length - 1; j++) {
                next[j] = cells[j - 1] == cells[j + 1] ? 1 : 0;
            }

            // Stringify? the cells.
            String key = Arrays.toString(next);

            // We have already seen this iteration of the cells so we should be able to
            // calculate the final answer since it's basically just modulo operation from there.
            if (cellsToDay.containsKey(key)) {
                return dayToCells.get((N - 1) % dayToCells.size());
            } else {
                cellsToDay.put(key, i);
                dayToCells.put(i, next);
            }

            // swapping cells and next for next round
            cells = next;
        }

        // not enough iterations to find a pattern
        return cells;
    }

}
