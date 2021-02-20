package array;

import java.util.HashSet;
import java.util.Set;

/**
 * @author sarvo on 2/17/21.
 *
 * Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.
 *
 * There is only one repeated number in nums, return this repeated number.
 *
 * Example 1:
 * Input: nums = [1,3,4,2,2]
 * Output: 2
 *
 * Example 2:
 * Input: nums = [3,1,3,4,2]
 * Output: 3
 */
public class FindtheDuplicateNumber {

    public static int findDuplicate(int[] nums) {

        Set<Integer> numSet = new HashSet<>();
        numSet.add(nums[0]);

        for (int i = 1; i < nums.length; i++) {
            if (numSet.contains(nums[i])) {
                return nums[i];
            }
            numSet.add(nums[i]);
        }

        return -1;
    }
}
