package heap;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * @author sarvo on 2/28/21.
 */
public class TopKFrequentElements {

    public int[] topKFrequent(int[] nums, int k) {
        if (nums.length == k) {
            return nums;
        }

        Map<Integer, Integer> map = new HashMap<>();
        for (int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        // init heap 'the less frequent element first'
        PriorityQueue<Integer> pq = new PriorityQueue<>((n1, n2) -> map.get(n1) - map.get(n2));

        // 2. keep k top frequent elements in the heap
        // O(N log k) < O(N log N) time
        for (int n : map.keySet()) {
            pq.add(n);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        int idx = 0;
        int[] result = new int[k];
        while (!pq.isEmpty()) {
            result[idx] = pq.poll();
            idx++;
        }

        return result;
    }
}
