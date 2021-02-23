package tree;

import helper.TreeNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * @author sarvo on 2/21/21.
 */
public class BoundaryofBinaryTree {

    public List<Integer> boundaryOfBinaryTree(TreeNode root) {
        if (root == null) {
            return new ArrayList<>();
        }
        List<Integer> result = new LinkedList<>();
        if (!isLeaf(root)) {
            result.add(root.val);
        }

        TreeNode node1 = root.left;
        while (node1 != null) {
            if (!isLeaf(node1)) {
                result.add(node1.val);
            }

            if (node1.left != null) {
                node1 = node1.left;
            } else {
                node1 = node1.right;
            }
        }

        addLeaves(root, result);

        List<Integer> temp = new LinkedList<>();
        TreeNode node2 = root.right;
        while (node2 != null) {
            if (!isLeaf(node2)) {
                temp.add(node2.val);
            }

            if (node2.right != null) {
                node2 = node2.right;
            } else {
                node2 = node2.left;
            }
        }
        Collections.reverse(temp);
        result.addAll(temp);

        return result;
    }

    private void addLeaves(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        if (isLeaf(node)) {
            result.add(node.val);
        }

        addLeaves(node.left, result);
        addLeaves(node.right, result);
    }

    private boolean isLeaf(TreeNode node) {
        return node.left == null && node.right == null;
    }
}
