package array;

import java.util.*;

/**
 * @author sarvo on 2/16/21.
 * <p>
 * Given an array nums of n integers, are there elements a, b, c in nums such that a + b + c = 0? Find all unique triplets in the array which gives the sum of zero.
 * <p>
 * Notice that the solution set must not contain duplicate triplets.
 * Example 1:
 * <p>
 * Input: nums = [-1,0,1,2,-1,-4]
 * Output: [[-1,-1,2],[-1,0,1]]
 */
public class ThreeSum {

    public static void main(String[] args) {
        int[] nums = new int[]{-1, 0, 1, 2, -1, -4};
        threeSum(nums).forEach(l -> System.out.println(l.toString()));
    }

    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 3) {
            return result;
        }

        Arrays.sort(nums);

        for (int i = 0; i < nums.length && nums[i] <= 0; i++) {
            // check for unique numbers
            if (i == 0 || nums[i - 1] != nums[i]) {
                twoSum(result, nums, i);
            }
        }

        return result;
    }

    public static void twoSum(List<List<Integer>> result, int[] nums, int start) {
        int left = start + 1, right = nums.length - 1;
        while (left < right) {
            int sum = nums[start] + nums[left] + nums[right];
            if (sum > 0) {
                right--;
            } else if (sum < 0) {
                left++;
            } else {
                result.add(Arrays.asList(nums[start], nums[left], nums[right]));
                left++;
                right--;

                // check for unique numbers
                while (left < right && nums[left] == nums[left - 1]) {
                    left++;
                }
            }
        }
    }
}
