package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/18/21.
 *
 * Reverse a singly linked list.
 *
 * Example:
 *
 * Input: 1->2->3->4->5->NULL
 * Output: 5->4->3->2->1->NULL
 * Follow up:
 *
 * A linked list can be reversed either iteratively or recursively. Could you implement both?
 */
public class ReverseLinkedList {

    public static void main(String[] args) {
        int[] nums1 = {1,2,3,4,5,6};
        ListNode listNode1 = ConstructLinkedList.buildLinkedList(nums1);

        ListNode reverseList = reverseList(listNode1);
        ConstructLinkedList.fetchLinkedList(reverseList);

        ListNode listNode2 = ConstructLinkedList.buildLinkedList(nums1);

        reverseList = reverseListRec(listNode2);
        ConstructLinkedList.fetchLinkedList(reverseList);
    }

    /**
     * Iterative solution.
     */
    public static ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode curr = head;
        ListNode prev = null;
        ListNode next = null;

        while (curr != null) {
            next = curr.next;

            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    /**
     * Recursive solution
     */
    public static ListNode reverseListRec(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode second = head.next;
        head.next = null;

        ListNode rest = reverseListRec(second);
        second.next = head;

        return rest;
    }
}
