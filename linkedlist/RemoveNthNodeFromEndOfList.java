package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/19/21.
 * <p>
 * Given the head of a linked list, remove the nth node from the end of the list and return its head.
 * <p>
 * Follow up: Could you do this in one pass?
 * <p>
 * Example 1:
 * <p>
 * <p>
 * Input: head = [1,2,3,4,5], n = 2
 * Output: [1,2,3,5]
 * Example 2:
 * <p>
 * Input: head = [1], n = 1
 * Output: []
 * Example 3:
 * <p>
 * Input: head = [1,2], n = 1
 * Output: [1]
 */
public class RemoveNthNodeFromEndOfList {

    public static void main(String[] args) {
        int[] nums1 = {1};
        ListNode listNode1 = ConstructLinkedList.buildLinkedList(nums1);

        ListNode reverseList = removeNthFromEnd(listNode1, 1);
        ConstructLinkedList.fetchLinkedList(reverseList);
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null) {
            return null;
        }

        ListNode helper = new ListNode(0);
        helper.next = head;

        ListNode slow = helper;
        ListNode fast = helper;

        while (n >= 0) {
            fast = fast.next;
            n--;
        }

        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return helper.next;
    }
}
