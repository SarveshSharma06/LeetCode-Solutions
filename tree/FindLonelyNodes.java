package tree;

import helper.TreeNode;

import java.util.ArrayList;
import java.util.List;

/**
 * @author sarvo on 2/20/21.
 */
public class FindLonelyNodes {

    public static List<Integer> getLonelyNodes(TreeNode root) {

        if (root == null || (root.left == null && root.right == null)) {
            return new ArrayList<>();
        }

        List<Integer> result = new ArrayList<>();

        getLonelyNodes(root, result);

        return result;
    }

    public static void getLonelyNodes(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }

        if (node.left == null && node.right != null) {
            result.add(node.right.val);
        } else if (node.right == null && node.left != null) {
            result.add(node.left.val);
        }

        getLonelyNodes(node.left, result);
        getLonelyNodes(node.right, result);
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

        System.out.println(getLonelyNodes(root).toString());
    }
}
