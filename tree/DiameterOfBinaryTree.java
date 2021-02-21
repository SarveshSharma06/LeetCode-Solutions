package tree;

import helper.TreeNode;

/**
 * @author sarvo on 2/20/21.
 * <p>
 * Given a binary tree, you need to compute the length of the diameter of the tree.
 * The diameter of a binary tree is the length of the longest path between any two nodes in a tree. This path may or may not pass through the root.
 * <p>
 * Example:
 * Given a binary tree
 * 1
 * / \
 * 2   3
 * / \
 * 4   5
 * Return 3, which is the length of the path [4,2,1,3] or [5,2,1,3].
 * <p>
 * Note: The length of path between two nodes is represented by the number of edges between them.
 */
public class DiameterOfBinaryTree {

    public int diameterOfBinaryTree(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int diameter = 1 + height(root.right) + height(root.left);

        return Math.max(diameter, Math.max(diameterOfBinaryTree(root.left), diameterOfBinaryTree(root.right)));
    }

    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftHt = height(node.left) + 1;
        int rightHt = height(node.right) + 1;

        return Math.max(leftHt, rightHt);
    }

    int maxDiameter;
    public int diameterOfBinaryTreeAlt(TreeNode root) {
        maxDiameter = 1;
        depth(root);
        return maxDiameter - 1;
    }

    public int depth(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftDepth = depth(node.left);
        int rightDepth = depth(node.right);

        int diameter = leftDepth + rightDepth + 1;

        maxDiameter = Math.max(maxDiameter, diameter);

        return Math.max(leftDepth, rightDepth) + 1;
    }
}
