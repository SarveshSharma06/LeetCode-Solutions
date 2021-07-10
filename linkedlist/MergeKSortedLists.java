package linkedlist;

import helper.ConstructLinkedList;
import helper.ListNode;

import java.util.PriorityQueue;

/**
 * @author sarvo on 2/20/21.
 */
public class MergeKSortedLists {

    public static void main(String[] args) {
        int[] nums1 = {1,2,3,4,5};
        ListNode listNode1 = ConstructLinkedList.buildLinkedList(nums1);

        int[] nums2 = {1,2,3};
        ListNode listNode2 = ConstructLinkedList.buildLinkedList(nums2);

        int[] nums3 = {1,2,3,4,5,6,7,8};
        ListNode listNode3 = ConstructLinkedList.buildLinkedList(nums3);

        ListNode[] arr = new ListNode[3];
        arr[0] = listNode1;
        arr[1] = listNode2;
        arr[2] = listNode3;

        ListNode mergeNodes = mergeKLists(arr);
        ConstructLinkedList.fetchLinkedList(mergeNodes);

        ListNode mergeNodesPq = mergeKListsPQ(arr);
        ConstructLinkedList.fetchLinkedList(mergeNodesPq);
    }

    public static ListNode mergeKLists(ListNode[] lists) {

        int last = lists.length - 1;

        while (last != 0) {
            int i = 0, j = last;

            while (i < j) {
                lists[i] = sortedMerge(lists[i], lists[j]);

                i++;
                j--;

                if (i >= j) {
                    last = j;
                }
            }
        }

        return lists[0];
    }

    private static ListNode sortedMerge(ListNode l1, ListNode l2) {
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

    public static ListNode mergeKListsPQ(ListNode[] lists) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (ListNode list : lists) {
            while (list != null) {
                pq.add(list.val);
                list = list.next;
            }
        }

        ListNode result = new ListNode(0);
        ListNode helper = result;

        while (!pq.isEmpty()) {
            helper.next = new ListNode(pq.poll());
            helper = helper.next;
        }

        return result.next;
    }

}
