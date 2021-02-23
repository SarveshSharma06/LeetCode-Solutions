package tree;

import helper.TreeNode;

import java.util.ArrayList;
import java.util.List;

/**
 * @author sarvo on 2/20/21.
 * <p>
 * You are given the root of a binary tree containing digits from 0 to 9 only.
 * <p>
 * Each root-to-leaf path in the tree represents a number.
 * <p>
 * For example, the root-to-leaf path 1 -> 2 -> 3 represents the number 123.
 * Return the total sum of all root-to-leaf numbers.
 * <p>
 * A leaf node is a node with no children.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * <p>
 * Input: root = [1,2,3]
 * Output: 25
 * Explanation:
 * The root-to-leaf path 1->2 represents the number 12.
 * The root-to-leaf path 1->3 represents the number 13.
 * Therefore, sum = 12 + 13 = 25.
 */
public class SumRoottoLeafNumbers {

    int rootToLeaf = 0;
    public int sumNumbers(TreeNode root) {
        sumNumbersPreOrder(root, 0);
        return rootToLeaf;
    }

    public void sumNumbersPreOrder(TreeNode node, int currNum) {
        if (node == null) {
            return;
        }
        currNum = currNum * 10 + node.val;

        if (node.left == null && node.right == null) {
            rootToLeaf = rootToLeaf + currNum;
        }

        sumNumbersPreOrder(node.left, currNum);
        sumNumbersPreOrder(node.right, currNum);
    }
}
