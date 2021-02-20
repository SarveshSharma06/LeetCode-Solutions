package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/19/21.
 * <p>
 * Given a singly linked list L: L0→L1→…→Ln-1→Ln,
 * reorder it to: L0→Ln→L1→Ln-1→L2→Ln-2→…
 * <p>
 * You may not modify the values in the list's nodes, only nodes itself may be changed.
 * <p>
 * Example 1:
 * <p>
 * Given 1->2->3->4, reorder it to 1->4->2->3.
 * Example 2:
 * <p>
 * Given 1->2->3->4->5, reorder it to 1->5->2->4->3.
 */
public class ReorderList {

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 4, 5};
        ListNode listNode1 = ConstructLinkedList.buildLinkedList(nums1);

        reorderList(listNode1);
        ConstructLinkedList.fetchLinkedList(listNode1);
    }

    public static void reorderList(ListNode head) {
        if (head == null || head.next == null || head.next.next == null) {
            return;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        fast = reverse(slow.next);
        slow.next = null;

        combine(head, fast);
    }

    private static void combine(ListNode headHalf, ListNode secondHalf) {
        if (headHalf == null || secondHalf == null) return;

        ListNode preHead = new ListNode(0);
        ListNode helper = preHead;

        while (headHalf != null && secondHalf != null) {
            helper.next = headHalf;
            headHalf = headHalf.next;
            helper = helper.next;

            helper.next = secondHalf;
            secondHalf = secondHalf.next;
            helper = helper.next;
        }

        helper.next = headHalf == null ? secondHalf : headHalf;
    }

    public static ListNode reverse(ListNode node) {
        ListNode curr = node;
        ListNode prev = null, next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}
