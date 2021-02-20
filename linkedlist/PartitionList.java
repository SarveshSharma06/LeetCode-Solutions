package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/19/21.
 * <p>
 * Given the head of a linked list and a value x, partition it such that all nodes less than x come before nodes greater than or equal to x.
 * <p>
 * You should preserve the original relative order of the nodes in each of the two partitions.
 * <p>
 * Example 1:
 * <p>
 * Input: head = [1,4,3,2,5,2], x = 3
 * Output: [1,2,2,4,3,5]
 * Example 2:
 * <p>
 * Input: head = [2,1], x = 2
 * Output: [1,2]
 */
public class PartitionList {

    public static void main(String[] args) {
        int[] nums1 = {1, 4, 3, 2, 5, 2};
        ListNode listNode1 = ConstructLinkedList.buildLinkedList(nums1);

        ListNode reverseList = partition(listNode1, 3);
        ConstructLinkedList.fetchLinkedList(reverseList);
    }

    public static ListNode partition(ListNode head, int x) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode smallStart = null;
        ListNode smallEnd = null;
        ListNode bigStart = null;
        ListNode bigEnd = null;

        while (head != null) {
            ListNode helper = head.next;
            head.next = null;

            if (head.val < x) {
                if (smallStart == null) {
                    smallStart = head;
                    smallEnd = smallStart;
                } else {
                    smallEnd.next = head;
                    smallEnd = smallEnd.next;
                }
            } else {
                if (bigStart == null) {
                    bigStart = head;
                    bigEnd = bigStart;
                } else {
                    bigEnd.next = head;
                    bigEnd = bigEnd.next;
                }
            }

            head = helper;
        }

        if (smallStart == null) {
            return bigStart;
        }
        smallEnd.next = bigStart;

        return smallStart;
    }
}
