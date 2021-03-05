package array;

/**
 * @author sarvo on 2/16/21.
 * <p>
 * Given an integer array nums, find the contiguous subarray (containing at least one number) which has the largest sum and return its sum.
 * Example 1:
 * <p>
 * Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
 * Output: 6
 * Explanation: [4,-1,2,1] has the largest sum = 6.
 */
public class MaximumSubarray {

    public static void main(String[] args) {
        int[] nums = new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maxSubArray(nums));
    }

    public static int maxSubArrayDP(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }

        int maxSum = Integer.MIN_VALUE;
        int[] dp = new int[nums.length + 1];
        dp[0] = 0;

        for (int i = 0; i < nums.length; i++) {
            dp[i + 1] = Math.max(nums[i], dp[i] + nums[i]);
            maxSum = Math.max(maxSum, dp[i + 1]);
        }

        return maxSum;
    }

    public static int maxSubArray(int[] nums) {
        int len = nums.length;
        if (len == 1) {
            return nums[0];
        }

        int maxSum = nums[0];

        int currSum = nums[0];
        for (int i = 1; i < len; i++) {
            currSum = Math.max(nums[i], currSum + nums[i]);
            maxSum = Math.max(maxSum, currSum);
        }

        return maxSum;
    }
}
