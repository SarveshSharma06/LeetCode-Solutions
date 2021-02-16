package array;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * @author sarvo on 2/16/21.
 * <p>
 * Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals, and return an array of the non-overlapping intervals that cover all the intervals in the input.
 * <p>
 * Example 1:
 * <p>
 * Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
 * Output: [[1,6],[8,10],[15,18]]
 * Explanation: Since intervals [1,3] and [2,6] overlaps, merge them into [1,6].
 * Example 2:
 * <p>
 * Input: intervals = [[1,4],[4,5]]
 * Output: [[1,5]]
 * Explanation: Intervals [1,4] and [4,5] are considered overlapping.
 */
public class MergeIntervals {

    public static void main(String[] args) {
        int[][] intervals = new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        merge(intervals);
    }

    public static int[][] merge(int[][] intervals) {
        if (intervals.length == 1) {
            return intervals;
        }

        List<int[]> result = new LinkedList<>();
        int rows = intervals.length;

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 1; i <= rows; i++) {
            int minLeft = intervals[i - 1][0];
            int maxRight = intervals[i - 1][1];

            while (i < rows && intervals[i][0] <= maxRight) {
                maxRight = Math.max(maxRight, intervals[i][1]);
                i++;
            }

            result.add(new int[]{minLeft, maxRight});
        }

        return result.toArray(new int[result.size()][]);
    }
}
