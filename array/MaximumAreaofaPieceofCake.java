package array;

import java.util.Arrays;

/**
 * @author sarvo on 3/6/21.
 */
public class MaximumAreaofaPieceofCake {

    public static int maxArea(int h, int w, int[] horizontalCuts, int[] verticalCuts) {
        Arrays.sort(horizontalCuts);
        Arrays.sort(verticalCuts);

        long maxVerticalGap = maxGap(verticalCuts, w);
        long maxHoriGap = maxGap(horizontalCuts, h);

        return (int) ((maxVerticalGap * maxHoriGap) % 1000000007);
    }

    public static int maxGap(int[] cutsArr, int length) {
        int maxGap = 0;
        int prevCut = 0;

        for (Integer currCut : cutsArr) {
            int currGap = currCut - prevCut;
            maxGap = Math.max(maxGap, currGap);

            prevCut = currCut;
        }

        // calculate maxGap considering bottom line.
        maxGap = Math.max(maxGap, length - cutsArr[cutsArr.length - 1]);

        return maxGap;
    }
}
