package heap;

import helper.ListNode;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * @author sarvo on 2/28/21.
 */
public class MergekSortedLists {

    public ListNode mergeKLists(ListNode[] lists) {

        if (lists == null) {
            return null;
        }
        if (lists.length == 1) {
            return lists[0];
        }

        PriorityQueue<ListNode> pq = new PriorityQueue<>(Comparator.comparing(a -> a.val));

        for (ListNode list : lists) {
            if (list != null) {
                pq.add(list);
            }
        }

        ListNode head = null, last = null;

        while (!pq.isEmpty()) {
            ListNode min = pq.poll();

            if (head == null) {
                head = last = min;
            } else {
                last.next = min;
                last = last.next;
            }

            if (min.next != null) {
                pq.add(min.next);
            }
        }

        return head;
    }
}
