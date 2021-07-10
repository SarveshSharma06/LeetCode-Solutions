package tree;

import helper.TreeNode;

/**
 * @author sarvo on 3/9/21.
 */
public class BinaryTreeTilt {

    private int totalTilt = 0;

    public int findTilt(TreeNode root) {
        if (root == null) {
            return totalTilt;
        }

        dfs(root);
        return totalTilt;
    }

    private int dfs(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftSum = dfs(node.left);
        int rightSum = dfs(node.right);

        int tilt = Math.abs(leftSum - rightSum);
        totalTilt = totalTilt + tilt;

        return node.val + leftSum + rightSum;
    }
}
