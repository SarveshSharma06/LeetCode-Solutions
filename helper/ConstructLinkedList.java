package leetcode.helper;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by sarvo on 10/14/15.
 */
public class ConstructLinkedList {

    static List<Integer> result = new ArrayList<>();

    public static void main(String[] args) {
        int[] nums = {11,2,3,4,5,6,7,8,9};
        if(nums.length > 0) {
            ListNode listNode = buildLinkedList(nums);
            fetchLinkedList(listNode);
        }
    }

    public static ListNode buildLinkedList(int[] nums) {
        ListNode listNode = new ListNode(nums[0]);

        for(int i = 1; i < nums.length; i++) {
            addNode(listNode, nums[i]);
        }
        return listNode;
    }

    public static ListNode addNode(ListNode listNode, int val) {
        ListNode temp = new ListNode(val);
        while(listNode.next != null)
            listNode = listNode.next;

        listNode.next = temp;
        return listNode;
    }

    public static List<Integer> fetchLinkedList(ListNode listNode) {
        result.clear();
        if (listNode == null)
            return result;

        while(listNode != null) {
            result.add(listNode.val);
            listNode = listNode.next;
        }
        for (int value : result) {
            System.out.print("[" + value + "] ");
        }
        System.out.println("");
        return result;
    }
}
