package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/18/21.
 * <p>
 * Reverse a linked list from position m to n. Do it in one-pass.
 * <p>
 * Note: 1 ≤ m ≤ n ≤ length of list.
 * <p>
 * Example:
 * <p>
 * Input: 1->2->3->4->5->NULL, m = 2, n = 4
 * Output: 1->4->3->2->5->NULL
 */
public class ReverseLinkedListII {

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 4, 5};
        ListNode listNode1 = ConstructLinkedList.buildLinkedList(nums1);

        ListNode reverseList = reverseBetween(listNode1, 2, 4);
        ConstructLinkedList.fetchLinkedList(reverseList);
    }

    public static ListNode reverseBetween(ListNode head, int m, int n) {

        if (head == null || head.next == null || m >= n) {
            return head;
        }

        ListNode prev = null;
        ListNode curr = head;

        while (curr != null && m > 1) {
            prev = curr;
            curr = curr.next;
            m--;
            n--;
        }

        ListNode prevHelper = prev;
        ListNode currHelper = curr;

        ListNode next = null;

        // Iteratively reverse the nodes until n becomes 0.
        while (n > 0) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

            n--;
        }

        if (prevHelper != null) {
            prevHelper.next = prev;
        } else {
            head = prev;
        }

        currHelper.next = curr;
        return head;
    }
}
