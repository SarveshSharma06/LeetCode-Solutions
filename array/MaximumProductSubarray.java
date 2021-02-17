package array;

/**
 * @author sarvo on 2/17/21.
 * <p>
 * Given an integer array nums, find the contiguous subarray within an array (containing at least one number) which has the largest product.
 * <p>
 * Example 1:
 * <p>
 * Input: [2,3,-2,4]
 * Output: 6
 * Explanation: [2,3] has the largest product 6.
 * Example 2:
 * <p>
 * Input: [-2,0,-1]
 * Output: 0
 * Explanation: The result cannot be 2, because [-2,-1] is not a subarray.
 */
public class MaximumProductSubarray {

    public static void main(String[] args) {
        int[] nums = new int[]{2, 3, -2, 4};
        System.out.println(maxProduct(nums));
    }

    public static int maxProduct(int[] nums) {

        if (nums == null || nums.length < 1) {
            return 0;
        }

        int maxSoFar = nums[0];
        int minSoFar = nums[0];
        int maxProduct = maxSoFar;

        for (int i = 1; i < nums.length; i++) {

            int tempMax = Math.max(nums[i], Math.max(maxSoFar * nums[i], minSoFar * nums[i]));
            minSoFar = Math.min(nums[i], Math.min(maxSoFar * nums[i], minSoFar * nums[i]));
            maxSoFar = tempMax;

            maxProduct = Math.max(maxProduct, maxSoFar);
        }

        return maxProduct;
    }
}
