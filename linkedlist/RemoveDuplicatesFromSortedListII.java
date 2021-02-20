package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/19/21.
 * <p>
 * Given the head of a sorted linked list, delete all nodes that have duplicate numbers,
 * leaving only distinct numbers from the original list. Return the linked list sorted as well.
 * <p>
 * Example 1:
 * <p>
 * Input: head = [1,2,3,3,3,3,3,4,4,5]
 * Output: [1,2,5]
 */
public class RemoveDuplicatesFromSortedListII {

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 3, 3, 3, 3, 4, 4, 5};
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
        ListNode p = helper;

        while (p.next != null && p.next.next != null) {
            if (p.next.val == p.next.next.val) {
                int dup = p.next.val;
                while (p.next != null && p.next.val == dup) {
                    p.next = p.next.next;
                }
            } else {
                p = p.next;
            }
        }
        return helper.next;
    }
}
