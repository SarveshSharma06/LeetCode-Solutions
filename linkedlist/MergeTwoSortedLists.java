package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/18/21.
 *
 * Merge two sorted linked lists and return it as a sorted list.
 * The list should be made by splicing together the nodes of the first two lists.
 *
 * Example 1:
 *
 * Input: l1 = [1,2,4], l2 = [1,3,4]
 * Output: [1,1,2,3,4,4]
 */
public class MergeTwoSortedLists {

    public static void main(String[] args) {
        int[] nums1 = {1,2,3,4,5};
        ListNode listNode1 = ConstructLinkedList.buildLinkedList(nums1);

        int[] nums2 = {1,2,3};
        ListNode listNode2 = ConstructLinkedList.buildLinkedList(nums2);

        ListNode sumNodes = mergeTwoLists(listNode1, listNode2);
        ConstructLinkedList.fetchLinkedList(sumNodes);
    }

    public static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        if (l1 == null) {
            return l2;
        } else if (l2 == null) {
            return l1;
        }

        ListNode result = new ListNode(0);
        ListNode helper = result;

        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                helper.next = new ListNode(l1.val);
                l1 = l1.next;
            } else {
                helper.next = new ListNode(l2.val);
                l2 = l2.next;
            }

            helper = helper.next;
        }

        if (l1 != null) {
            helper.next = l1;
        }
        if (l2 != null) {
            helper.next = l2;
        }

        return result.next;
    }
}
