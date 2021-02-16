package slidingwindow;

/**
 * @author sarvo on 2/15/21.
 * <p>
 * Given an array A of 0s and 1s, we may change up to K values from 0 to 1.
 * <p>
 * Return the length of the longest (contiguous) subarray that contains only 1s.
 */
public class MaxConsecutiveOnes {

    public static void main(String[] args) {
        int[] nums = new int[]{0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1};
        System.out.println(longestOnes(nums, 3));
    }

    public static int longestOnes(int[] A, int K) {
        if (A.length <= K) {
            return A.length;
        }

        int windowSize = 0;
        for (int left = 0, right = 0; right < A.length; right++) {
            windowSize++;

            // If we included a zero in the window we reduce the value of K.
            // Since K is the maximum zeros allowed in a window.
            if (A[right] == 0) {
                K--;
            }

            // A negative K denotes we have consumed all allowed flips and window has
            // more than allowed zeros, thus increment left pointer by 1 to keep the window size same.
            if (K < 0) {
                // as we keep moving right pointer and K being less than 0, we also keep moving left pointer.. final windowSize will reflect the max length of consecutive 1's
                windowSize--;
                // If the left element to be thrown out is zero we increase K.
                if (A[left] == 0) {
                    K++;
                }
                left++;
            }
        }

        return windowSize;
    }
}
