package tree;

import helper.ConstructBinaryTree;
import helper.TreeNode;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author sarvo on 2/20/21.
 *
 * A path in a binary tree is a sequence of nodes where each pair of adjacent nodes in the sequence has an edge connecting them.
 * A node can only appear in the sequence at most once. Note that the path does not need to pass through the root.
 *
 * The path sum of a path is the sum of the node's values in the path.
 *
 * Given the root of a binary tree, return the maximum path sum of any path.
 */
public class BinaryTreeMaximumPathSum {

    public static void main(String[] args) {
        int[] inOrder = {4, 2, 5, 1, 6, 7, 3, 8};
        int[] preOrder = {1, 2, 4, 5, 3, 7, 6, 8};

        TreeNode treeNode = ConstructBinaryTree.buildTree(preOrder, inOrder);
        System.out.println(maxPathSum(treeNode));
    }

    public static int maxPathSum(TreeNode root) {
        AtomicInteger maxSum = new AtomicInteger(Integer.MIN_VALUE);
        calculateSum(root, maxSum);

        return maxSum.get();
    }

    private static int calculateSum(TreeNode node, AtomicInteger maxSum) {
        // base case: empty tree
        if (node == null) {
            return 0;
        }

        // find the maximum sum node-to-leaf path starting from the left child
        int leftSum = calculateSum(node.left, maxSum);
        // find the maximum sum node-to-leaf path starting from the right child
        int rightSum = calculateSum(node.right, maxSum);

        // find the maximum sum path "through" the current node
        int currSum = node.val + leftSum + rightSum;

        // update the maximum sum path found so far (Note that maximum sum path
        // "excluding" the current node in the subtree rooted at the current node
        // is already updated as we're doing postorder traversal)
        maxSum.set(Math.max(currSum, maxSum.get()));

        // it is important to return the maximum sum node-to-leaf path starting
        // from the current node

        // case 1: left child is null
        if (node.left == null) {
            return rightSum + node.val;
        }

        // case 2: right child is null
        if (node.right == null) {
            return leftSum + node.val;
        }

        // case 3: both left and right child exists
        return Math.max(leftSum, rightSum) + node.val;
    }
}
