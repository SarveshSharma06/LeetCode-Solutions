package tree;

import helper.TreeNode;

import java.util.ArrayList;
import java.util.List;

/**
 * @author sarvo on 2/20/21.
 *
 * Given the root of a binary search tree, rearrange the tree in in-order so that the leftmost node in the tree is
 * now the root of the tree, and every node has no left child and only one right child.
 *
 *
 *
 * Example 1:
 *
 *
 * Input: root = [5,3,6,2,4,null,8,1,null,null,null,7,9]
 * Output: [1,null,2,null,3,null,4,null,5,null,6,null,7,null,8,null,9]
 */
public class IncreasingOrderSearchTree {

    public TreeNode increasingBST(TreeNode root) {
        if (root == null || root.left == null) {
            return root;
        }

        List<Integer> values = new ArrayList<>();
        inOrder(root, values);

        TreeNode answer = new TreeNode(0);
        TreeNode curr = answer;
        for (int val : values) {
            TreeNode rightNode = new TreeNode(val);
            curr.right = rightNode;
            curr = curr.right;
        }
        return answer.right;
    }

    public void inOrder(TreeNode node, List<Integer> values) {
        if (node == null) {
            return;
        }
        inOrder(node.left, values);
        values.add(node.val);
        inOrder(node.right, values);
    }

}
