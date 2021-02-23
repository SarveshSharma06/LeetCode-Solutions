package tree;

import helper.TreeNode;

import java.util.LinkedList;
import java.util.List;

/**
 * @author sarvo on 2/20/21.
 */
public class LeafSimilarTrees {

    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<TreeNode> list1 = new LinkedList<>();
        List<TreeNode> list2 = new LinkedList<>();

        getLeafNodes(root1, list1);
        getLeafNodes(root2, list2);

        if (list1.size() != list2.size()) {
            return false;
        }

        for (int i = 0; i < list1.size(); i++) {
            if (list1.get(i).val != list2.get(i).val) {
                return false;
            }
        }

        return true;
    }

    public void getLeafNodes(TreeNode root, List<TreeNode> leafNodes) {
        if (root == null) {
            return;
        }

        if (root.left == null && root.right == null) {
            leafNodes.add(root);
        }

        getLeafNodes(root.left, leafNodes);
        getLeafNodes(root.right, leafNodes);
    }
}
