package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/19/21.
 * <p>
 * Given the head of a sorted linked list, delete all duplicates such that each element appears only once.
 * Return the linked list sorted as well.
 */
public class RemoveDuplicatesFromSortedList {

    public static void main(String[] args) {
        int[] nums1 = {1, 1, 2, 3, 3};
        ListNode listNode1 = ConstructLinkedList.buildLinkedList(nums1);

        ListNode sumNodes = deleteDuplicates(listNode1);
        ConstructLinkedList.fetchLinkedList(sumNodes);
    }

    public static ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode helper = new ListNode(0);
        helper.next = head;

        while (head != null && head.next != null) {
            if (head.val == head.next.val) {
                head.next = head.next.next;
            } else {
                head = head.next;
            }
        }

        return helper.next;
    }
}
