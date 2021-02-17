package array;

import java.util.Arrays;

/**
 * @author sarvo on 2/16/21.
 * <p>
 * Given an array nums of n integers where n > 1,  return an array output such that output[i] is equal to the product of all the elements of nums except nums[i].
 * <p>
 * Example:
 * <p>
 * Input:  [1,2,3,4]
 * Output: [24,12,8,6]
 * 1,1,2,6
 * 24,12,4,1
 */
public class ProductOfArrayExceptSelf {

    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 4};
        System.out.println(Arrays.toString(productExceptSelf(nums)));
    }

    public static int[] productExceptSelf(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return nums;
        }
        int[] result = new int[nums.length];

        // result[i] contains the product of all the elements to the left
        // Note: for the element at index '0', there are no elements to the left, so the answer[0] would be 1
        result[0] = 1;
        for (int i = 0; i < nums.length - 1; i++) {
            result[i + 1] = result[i] * nums[i];
        }

        // R contains the product of all the elements to the right
        // Note: for the element at index 'length - 1', there are no elements to the right, so the R would be 1
        int R = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            result[i] = result[i] * R;
            R = R * nums[i];
        }

        return result;
    }
}
