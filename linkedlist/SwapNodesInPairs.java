package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/19/21.
 * <p>
 * * Given a linked list, swap every two adjacent nodes and return its head.
 * *
 * * For example,
 * * Given 1->2->3->4, you should return the list as 2->1->4->3.
 * *
 * * Your algorithm should use only constant space. You may not modify the values in the list, only nodes itself can be changed.
 */
public class SwapNodesInPairs {

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        ListNode listNode = ConstructLinkedList.buildLinkedList(nums);
        listNode = swapPairs(listNode);
        ConstructLinkedList.fetchLinkedList(listNode);
    }

    public static ListNode swapPairs(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode helper = new ListNode(0);
        helper.next = head;
        ListNode current = helper;

        while (current.next != null && current.next.next != null) {
            /**
             * current's next is firstNode  current's next's next is secondNode
             */
            ListNode firstNode = current;
            ListNode secondNode = current.next.next;

            firstNode.next = secondNode.next;

            /**
             * current's next is secondNode  current's next's next is firstNode
             */
            current.next = secondNode;
            current.next.next = firstNode;

            /**
             * Jump 2 spots.
             */
            current = current.next.next;
        }

        return helper.next;
    }
}
