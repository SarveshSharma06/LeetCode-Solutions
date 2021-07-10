package slidingwindow;

import java.util.*;

/**
 * @author sarvo on 2/15/21.
 * <p>
 * ou are given an array of integers nums, there is a sliding window of size k which is moving from the very left of the array to the very right.
 * You can only see the k numbers in the window. Each time the sliding window moves right by one position.
 * <p>
 * Return the max sliding window.
 */
public class SlidingWindowMaximum {

    public static void main(String[] args) {
        int[] nums = new int[]{1,3,-1,-3,5,3,6,7};

        int [] result = maxSlidingWindowUsingPriorityQueue(nums, 3);
        System.out.println(Arrays.toString(result));

        result = maxSlidingWindowUsingDeQueue(nums, 3);
        System.out.println(Arrays.toString(result));
    }

    /**
     * Complexity Analysis:
     *
     * Time Complexity: O(N * Log k).
     * Insertion, deletion and search takes log k time in a AVL tree. So the overall time Complexity is O(N * log k)
     *
     * Space Complexity: O(k).
     * The space required to store k elements in a BST is O(k).
     *
     * Exceeds time limit on LeetCode.
     */
    public static int[] maxSlidingWindowUsingPriorityQueue(int[] nums, int k) {
        int len = nums.length;
        int[] result = new int[len - k + 1];

        // will store highest value at peek  (Max Heap)
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < k; i++) {
            priorityQueue.add(nums[i]);
        }
        result[0] = priorityQueue.peek();

        for (int i = k; i < len; i++) {
            priorityQueue.remove(nums[i - k]);
            priorityQueue.add(nums[i]);

            result[i - k + 1] = priorityQueue.peek();
        }

        return result;
    }

    /**
     * Idea is to keep adding latest indexes at the Last position in Deque.
     *
     * Time Complexity: O(N).
     */
    public static int[] maxSlidingWindowUsingDeQueue(int[] nums, int k) {
        int len = nums.length;
        int[] result = new int[len - k + 1];

        // stores index of integers
        Deque<Integer> deque = new LinkedList<>();

        /* Process first k (or first window) elements of array */
        for (int i = 0; i < k; i++) {

            // For every element, the previous smaller elements are useless so remove them from dequeue
            while(!deque.isEmpty() &&  nums[i] >= nums[deque.peekLast()]) {
                // remove the rear
                deque.removeLast();
            }
            // Add index of new element at rear of queue
            deque.addLast(i);
        }

        for (int i = k; i < len; i++) {
            // The element at the front of the queue is the largest element of previous window
            result[i - k] = nums[deque.peek()];

            // Remove the elements which are out of this window
            while ((!deque.isEmpty()) && deque.peek() <= i - k) {
                deque.removeFirst();
            }

            // Remove all elements smaller than the currently being added element (remove useless elements)
            while ((!deque.isEmpty()) && nums[i] >= nums[deque.peekLast()]) {
                deque.removeLast();
            }

            // Add current element at the rear of deque
            deque.addLast(i);
        }
        result[result.length - 1] = nums[deque.peek()];
        return result;
    }
}
