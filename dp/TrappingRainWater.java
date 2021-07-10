package dp;

/**
 * @author sarvo on 3/8/21.
 */
public class TrappingRainWater {

    public int trap(int[] height) {

        int[] leftToRight = new int[height.length];
        int[] rightToLeft = new int[height.length];

        leftToRight[0] = height[0];
        for (int i = 1; i < height.length; i++) {
            leftToRight[i] = Math.max(leftToRight[i - 1], height[i]);
        }

        rightToLeft[height.length - 1] = height[height.length - 1];
        for (int i = height.length - 2; i >= 0; i--) {
            rightToLeft[i] = Math.max(rightToLeft[i + 1], height[i]);
        }

        int totalWater = 0;
        for (int i = 1; i < height.length - 1; i++) {
            totalWater = totalWater + Math.min(leftToRight[i], rightToLeft[i]) - height[i];
        }

        return totalWater;
    }
}
