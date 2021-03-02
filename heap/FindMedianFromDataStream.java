package heap;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * @author sarvo on 2/27/21.
 */
public class FindMedianFromDataStream {

    PriorityQueue<Integer> maxPQ;
    PriorityQueue<Integer> minPQ;

    public class MedianFinder {

        /**
         * initialize your data structure here.
         */
        public MedianFinder() {
            minPQ = new PriorityQueue<>();
            maxPQ = new PriorityQueue<>(Collections.reverseOrder());
        }

        public void addNum(int num) {
            if (minPQ.isEmpty() && maxPQ.isEmpty()) {
                maxPQ.add(num);

            } else if (num > maxPQ.peek()) {
                minPQ.add(num);
                if (minPQ.size() - maxPQ.size() >= 2) {
                    maxPQ.add(minPQ.poll());
                }
            } else {
                maxPQ.add(num);
                if (maxPQ.size() - minPQ.size() >= 2) {
                    minPQ.add(maxPQ.poll());
                }
            }
        }

        public double findMedian() {
            if (maxPQ.size() == minPQ.size()) {
               return ((double) minPQ.peek() + (double) maxPQ.peek()) / 2;
            } else if (minPQ.size() > maxPQ.size()) {
                return minPQ.peek();
            }

            return maxPQ.peek();
        }

    }
}
