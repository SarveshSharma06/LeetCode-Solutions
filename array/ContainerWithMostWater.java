package array;

/**
 * @author sarvo on 2/17/21.
 * <p>
 * Given n non-negative integers a1, a2, ..., an , where each represents a point at coordinate (i, ai).
 * n vertical lines are drawn such that the two endpoints of the line i is at (i, ai) and (i, 0).
 * <p>
 * Find two lines, which, together with the x-axis forms a container, such that the container contains the most water.
 * <p>
 * <p>
 * Example 1:
 * <p>
 * <p>
 * Input: height = [1,8,6,2,5,4,8,3,7]
 * Output: 49
 * Explanation: The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7]. In this case, the max area of water (blue section) the container can contain is 49.
 */
public class ContainerWithMostWater {

    public static void main(String[] args) {
        int[] height = new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(maxArea(height));
    }

    public static int maxArea(int[] height) {
        if (height == null || height.length <= 1) {
            return 0;
        }

        int maxArea = 0;
        int left = 0, right = height.length - 1;

        while (left < right) {

            boolean isLeftSmall = height[left] < height[right];

            int smallerLine = isLeftSmall ? height[left] : height[right];
            maxArea = Math.max(maxArea, smallerLine * (right - left));

            if (isLeftSmall) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }
}
