package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/18/21.
 * <p>
 * You are given two non-empty linked lists representing two non-negative integers.
 * The digits are stored in reverse order, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.
 * <p>
 * You may assume the two numbers do not contain any leading zero, except the number 0 itself.
 */
public class AddTwoNumbers {

    public static void main(String[] args) {
        int[] nums1 = {9, 9, 9, 9, 9, 9};
        ListNode listNode1 = ConstructLinkedList.buildLinkedList(nums1);

        int[] nums2 = {9, 9, 9};
        ListNode listNode2 = ConstructLinkedList.buildLinkedList(nums2);

        ListNode sumNodes = addTwoNumbers(listNode1, listNode2);
        ConstructLinkedList.fetchLinkedList(sumNodes);
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        if (l1 == null) {
            return l2;
        } else if (l2 == null) {
            return l1;
        }

        ListNode result = new ListNode(0);
        ListNode helper = result;

        int carry = 0;
        while (l1 != null && l2 != null) {
            int sum = l1.val + l2.val + carry;

            if (sum >= 10) {
                sum = sum % 10;
                carry = 1;
            } else {
                carry = 0;
            }

            ListNode node = new ListNode(sum);
            helper.next = node;

            l1 = l1.next;
            l2 = l2.next;
            helper = helper.next;
        }

        while (l1 != null) {
            int sum = carry + l1.val;
            if (sum >= 10) {
                sum = sum % 10;
                carry = 1;
            } else {
                carry = 0;
            }

            ListNode node = new ListNode(sum);
            helper.next = node;

            l1 = l1.next;
            helper = helper.next;
        }

        while (l2 != null) {
            int sum = carry + l2.val;
            if (sum >= 10) {
                sum = sum % 10;
                carry = 1;
            } else {
                carry = 0;
            }

            ListNode node = new ListNode(sum);
            helper.next = node;

            l2 = l2.next;
            helper = helper.next;
        }

        if (carry == 1) {
            ListNode node = new ListNode(1);
            helper.next = node;
        }

        return result.next;
    }
}
