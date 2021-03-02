package practice;

/**
 * @author sarvo on 3/1/21.
 */
public class ReverseArray {

    public static void reverseArray(int [] nums) {
        int start = 0, end = nums.length - 1;

        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
    }
}
