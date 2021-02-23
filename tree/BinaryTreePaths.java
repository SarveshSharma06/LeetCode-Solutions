package tree;

import helper.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * @author sarvo on 2/20/21.
 */
public class BinaryTreePaths {

    public static List<String> binaryTreePathsUsingStack(TreeNode root) {
        Stack<TreeNode> nodeStack = new Stack<>();
        Stack<String> pathStack = new Stack<>();
        if (root == null) {
            return new ArrayList<>();
        }
        List<String> result = new ArrayList<>();

        nodeStack.push(root);
        pathStack.push(String.valueOf(root.val));

        while (!nodeStack.isEmpty()) {
            TreeNode currNode = nodeStack.pop();
            String currPath = pathStack.pop();

            if (currNode.left == null && currNode.right == null) {
                result.add(currPath);
            }

            if (currNode.left != null) {
                nodeStack.add(currNode.left);
                pathStack.add(currPath + "->" + String.valueOf(currNode.left.val));
            }
            if (currNode.right != null) {
                nodeStack.add(currNode.right);
                pathStack.add(currPath + "->" + String.valueOf(currNode.right.val));
            }
        }

        return result;
    }

    public static List<String> binaryTreePaths(TreeNode root) {
        if (root == null) {
            return new ArrayList<>();
        }

        List<String> result = new ArrayList<>();
        binaryTreePaths(root, result, null);

        return result;
    }

    private static void binaryTreePaths(TreeNode node, List<String> result, String ans) {
        if (node == null) {
            return;
        }
        if (ans == null) {
            ans = String.valueOf(node.val);
        } else {
            ans = ans + "->" + String.valueOf(node.val);
        }
        if (node.left == null && node.right == null) {
            result.add(ans);
        }

        binaryTreePaths(node.left, result, ans);
        binaryTreePaths(node.right, result, ans);
    }

    public static void main(String[] args) {
        /* Construct the following tree
                  15
                /    \
               /      \
              10       20
             / \      /  \
            8   12   16  25
                    /
                   18
        */

        TreeNode root = new TreeNode(15);
        root.left = new TreeNode(10);
        root.right = new TreeNode(20);
        root.left.left = new TreeNode(8);
        root.left.right = new TreeNode(12);
        root.right.left = new TreeNode(16);
        root.right.right = new TreeNode(25);
        root.right.left.left = new TreeNode(18);
        root.right.left.left.left = new TreeNode(40);

        System.out.println(binaryTreePaths(root).toString());
        System.out.println(binaryTreePathsUsingStack(root).toString());
    }

}
