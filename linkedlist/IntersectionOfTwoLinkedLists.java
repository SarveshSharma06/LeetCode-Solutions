package linkedlist;

import helper.ListNode;

/**
 * @author sarvo on 2/19/21.
 *
 * Write a program to find the node at which the intersection of two singly linked lists begins.
 */
public class IntersectionOfTwoLinkedLists {



    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            if (headA == null || headB == null) {
                return null;
            }

            ListNode helperA = headA;
            ListNode helperB = headB;

            boolean endA = false, endB = false;

            while (helperA != null && helperB != null) {
                if (helperA == helperB) {
                    return helperA;
                }

                helperA = helperA.next;
                helperB = helperB.next;

                if (helperA == null && !endA) {
                    helperA = headB;
                    endA = true;
                }

                if (helperB == null && !endB) {
                    helperB = headA;
                    endB = true;
                }
            }

            return null;
        }
}
