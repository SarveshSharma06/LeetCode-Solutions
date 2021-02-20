package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

/**
 * @author sarvo on 2/20/21.
 * <p>
 * Given a singly linked list, group all odd nodes together followed by the even nodes.
 * Please note here we are talking about the node number and not the value in the nodes.
 * <p>
 * You should try to do it in place. The program should run in O(1) space complexity and O(nodes) time complexity.
 * <p>
 * Example 1:
 * <p>
 * Input: 1->2->3->4->5->NULL
 * Output: 1->3->5->2->4->NULL
 * Example 2:
 * <p>
 * Input: 2->1->3->5->6->4->7->NULL
 * Output: 2->3->6->7->1->5->4->NULL
 */
public class OddEvenLinkedList {

    public static void main(String[] args) {
        int[] nums = {2, 1, 3, 5, 6, 4, 7};
        ListNode listNode = ConstructLinkedList.buildLinkedList(nums);

        ListNode sumNodes = oddEvenList(listNode);
        ConstructLinkedList.fetchLinkedList(sumNodes);
    }

    public static ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null || head.next.next == null) {
            return head;
        }

        ListNode oddHead = head;
        ListNode evenHead = head.next;
        ListNode evenHelper = new ListNode(0);
        evenHelper.next = evenHead;

        while (evenHead != null && evenHead.next != null) {
            oddHead.next = evenHead.next;
            oddHead = oddHead.next;

            evenHead.next = oddHead.next;
            evenHead = evenHead.next;
        }

        oddHead.next = evenHelper.next;

        return head;
    }
}
