package array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * @author sarvo on 2/16/21.
 * <p>
 * Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
 * You may assume that each input would have exactly one solution, and you may not use the same element twice.
 * <p>
 * You can return the answer in any order.
 */
public class TwoSum {

    public static void main(String[] args) {
        int[] nums = new int[]{3,2,4};
        System.out.println(Arrays.toString(twoSum(nums, 6)));
    }

    public static int[] twoSum(int[] nums, int target) {

        int[] result = new int[2];
        if (nums == null || nums.length < 2) {
            return result;
        }

        // stores number, index
        Map<Integer, Integer> idxMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (idxMap.containsKey(target - nums[i])) {
                result[0] = idxMap.get(target - nums[i]);
                result[1] = i;
            } else {
                idxMap.put(nums[i], i);
            }
        }

        return result;
    }
}
