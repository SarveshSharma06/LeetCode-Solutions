package heap;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * @author sarvo on 2/28/21.
 */
public class KthLargestElementinanArray {

    public int findKthLargest(int[] nums, int k) {
        if (nums == null || nums.length < k) {
            return 0;
        }

        // max pq
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int n : nums) {
            pq.add(n);
        }

        for (int i = 0; i < k - 1; i++) {
            pq.poll();
        }

        return pq.peek();
    }

}
