package tree;

import helper.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author sarvo on 3/9/21.
 */
public class FindBottomLeftTreeValue {

    public int findBottomLeftValue(TreeNode root) {
        if (root == null) {
            return -1;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        int leftMostVal = root.val;

        while (!queue.isEmpty()) {
            leftMostVal = queue.peek().val;
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
        }

        return leftMostVal;
    }
}
