package tree;

import helper.TreeNode;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * @author sarvo on 3/9/21.
 */
public class TwoSumIVInputisaBST {

    public boolean findTarget(TreeNode root, int k) {

        if (root == null) {
            return false;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        Set<Integer> values = new HashSet<>();

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (values.contains(k - node.val)) {
                return true;
            }
            values.add(node.val);

            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }

        return false;
    }
}
