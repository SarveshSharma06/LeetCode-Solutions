package tree;

import helper.ListNode;
import helper.TreeNode;

/**
 * @author sarvo on 3/9/21.
 */
public class LinkedListinBinaryTree {

    public boolean isSubPath(ListNode head, TreeNode root) {

        if (head == null) {
            return true;
        } else if (root == null) {
            return false;
        }

        return isSubPathPresent(head, root) || isSubPath(head, root.left) || isSubPath(head, root.right);
    }

    public boolean isSubPathPresent(ListNode head, TreeNode node) {
        if (head == null) {
            return true;
        } else if (node == null) {
            return false;
        }
        if (node.val == head.val) {
            return isSubPathPresent(head.next, node.left) || isSubPathPresent(head.next, node.right);
        }

        return false;
    }
}
