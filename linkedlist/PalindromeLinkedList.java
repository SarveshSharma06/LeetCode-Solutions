package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/18/21.
 * <p>
 * Given a singly linked list, determine if it is a palindrome.
 * <p>
 * Example 1:
 * <p>
 * Input: 1->2
 * Output: false
 * Example 2:
 * <p>
 * Input: 1->2->2->1
 * Output: true
 * <p>
 * Follow up:
 * Could you do it in O(n) time and O(1) space?
 * <p>
 * 1->2->3->4->5->6
 */
public class PalindromeLinkedList {

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 4, 4, 5, 3, 2, 1};
        ListNode listNode1 = ConstructLinkedList.buildLinkedList(nums1);

        System.out.println(isPalindrome(listNode1));
    }

    public static boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }

        ListNode endOfFirstHalf = endOfFirstHalf(head);
        ListNode reverseSecondHalf = reverseSecondHalf(endOfFirstHalf.next);
        endOfFirstHalf.next = null;


        while (reverseSecondHalf != null) {
            if (head.val != reverseSecondHalf.val) {
                return false;
            }
            head = head.next;
            reverseSecondHalf = reverseSecondHalf.next;
        }

        return true;
    }

    private static ListNode reverseSecondHalf(ListNode head) {
        ListNode curr = head;
        ListNode prev = null, next = null;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    private static ListNode endOfFirstHalf(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
}
