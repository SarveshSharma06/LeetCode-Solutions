package leetcode.helper;

/**
 * Created by sarvo on 10/14/15.
 */
public class ListNode {
    public  int val;
    public ListNode next;

    public ListNode(int x) {
        val = x;
    }

    public static int size(ListNode listNode) {
        int count = 0;
        while (listNode != null) {
            listNode = listNode.next;
            count++;
        }
        return count;
    }
}
