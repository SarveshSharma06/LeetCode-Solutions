package array;

import java.util.HashMap;
import java.util.Map;

/**
 * @author sarvo on 2/16/21.
 * <p>
 * You are given a list of songs where the ith song has a duration of time[i] seconds.
 * <p>
 * Return the number of pairs of songs for which their total duration in seconds is divisible by 60.
 * Formally, we want the number of indices i, j such that i < j with (time[i] + time[j]) % 60 == 0.
 * <p>
 * Example 1:
 * <p>
 * Input: time = [30,160,150,200,40]
 * <p>
 * Output: 3
 * Explanation: Three pairs have a total duration divisible by 60:
 * (time[0] = 30, time[2] = 150): total duration 180
 * (time[1] = 20, time[3] = 100): total duration 120
 * (time[1] = 20, time[4] = 40): total duration 60
 * <p>
 * Example 2:
 * <p>
 * Input: time = [60,60,60]
 * Output: 3
 * Explanation: All three pairs have a total duration of 120, which is divisible by 60.
 */
public class PairsofSongsWithTotalDurationsDivisibleby60 {

    public static void main(String[] args) {
        int[] time = new int[]{30, 20, 150, 100, 40};
        System.out.println(numPairsDivisibleBy60(time));
    }

    public static int numPairsDivisibleBy60(int[] time) {
        if (time == null || time.length < 2) {
            return 0;
        }

        int remainders[] = new int[60];
        int count = 0;

        for (int i = 0; i < time.length; i++) {
            if (time[i] % 60 == 0) {

                // check if a%60==0 && b%60==0
                count = count + remainders[0];
            } else {

                // check if a%60+b%60==60
                count = count + remainders[60 - time[i] % 60];
            }

            // update the remainders
            remainders[time[i] % 60]++;
        }
        return count;
    }
}
