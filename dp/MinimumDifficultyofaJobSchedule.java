package dp;

import java.util.Arrays;

/**
 * @author sarvo on 3/5/21.
 * <p>
 * https://leetcode.com/problems/minimum-difficulty-of-a-job-schedule/discuss/1070611/Java-DFS-with-memoization-detailed-step-by-step-explanation
 */
public class MinimumDifficultyofaJobSchedule {

    public static void main(String[] args) {
        int[] jobs = new int[]{7, 1, 7, 1, 7, 1};
        System.out.println(minDifficulty(jobs, 3));
    }

    public static int minDifficulty(int[] jobArr, int days) {
        if (days > jobArr.length) {
            return -1;
        }
        return dfs(jobArr, days - 1, 0);
    }

    private static int dfs(int[] jobArr, int days, int idx) {
        //base case
        if (days == 0) {
            int max = jobArr[idx];
            for (int i = idx; i < jobArr.length; i++) {
                max = Math.max(max, jobArr[i]);
            }
            return max;
        }

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        //try out all ranges for that day
        for (int i = idx; i < jobArr.length - days; i++) {
            max = Math.max(max, jobArr[i]);
            min = Math.min(min, max + dfs(jobArr, days - 1, i + 1));
        }
        return min;
    }

    public static int minDifficultyDP(int[] k, int d) {
        if (d > k.length) {
            return -1;
        }

        //we now have a cache!
        //don't really need a row for the last day
        int[][] cache = new int[d - 1][k.length];
        for (int[] day : cache) {
            Arrays.fill(day, -1);
        }

        return dfsDP(k, d - 1, 0, cache);
    }

    private static int dfsDP(int[] k, int d, int pos, int[][] cache) {
        //base case
        if (d == 0) {
            int max = k[pos];
            for (int i = pos; i < k.length; i++) {
                max = Math.max(max, k[i]);
            }
            return max;
        }

        //just making sure we start indexing from 0, sorry about the confusion
        int day = cache.length - d;

        //we already have this in the cache, just return it right here
        if (cache[day][pos] != -1) {
            return cache[day][pos];
        }

        // same logic as naive recursion
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = pos; i < k.length - d; i++) {
            max = Math.max(max, k[i]);
            min = Math.min(min, max + dfsDP(k, d - 1, i + 1, cache));
        }

        // but now we're also updating the cache the first time we calculate this
        return cache[day][pos] = min;
    }
}
