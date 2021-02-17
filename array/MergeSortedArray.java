package array;

/**
 * @author sarvo on 2/17/21.
 * <p>
 * Given two sorted integer arrays nums1 and nums2, merge nums2 into nums1 as one sorted array.
 * <p>
 * The number of elements initialized in nums1 and nums2 are m and n respectively.
 * You may assume that nums1 has a size equal to m + n such that it has enough space to hold additional elements from nums2.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
 * Output: [1,2,2,3,5,6]
 * Example 2:
 * <p>
 * Input: nums1 = [1], m = 1, nums2 = [], n = 0
 * Output: [1]
 */
public class MergeSortedArray {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        if (nums2 == null || nums2.length == 0) {
            return;
        }

        int[] nums1Copy = new int[m];
        for (int i = 0; i < m; i++) {
            nums1Copy[i] = nums1[i];
        }

        int idx1 = 0, idx2 = 0;
        for (int idx = 0; idx < m + n; idx++) {

            if (idx2 >= n || (idx1 < m && nums1Copy[idx1] < nums2[idx2])) {
                nums1[idx] = nums1Copy[idx1];
                idx1++;
            } else {
                nums1[idx] = nums2[idx2];
                idx2++;
            }
        }
    }
}
