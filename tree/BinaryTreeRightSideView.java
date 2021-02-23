package tree;

import helper.TreeNode;

import java.util.*;

/**
 * @author sarvo on 2/21/21.
 */
public class BinaryTreeRightSideView {
    public List<Integer> rightSideView(TreeNode root) {
        if (root == null){
            return new ArrayList<>();
        }

        List<Integer> result = new LinkedList<>();
        // key: level, value: node value
        Map<Integer, Integer> map = new HashMap<>();

        rightSideViewUtil(root, map, 1);

        map.entrySet().forEach(entry -> {
            result.add(entry.getValue());
        });

        return result;
    }

    private void rightSideViewUtil(TreeNode node, Map<Integer, Integer> map, int level) {
        if (map.get(level) == null) {
            map.put(level, node.val);
        }

        if (node.right != null) {
            rightSideViewUtil(node.right, map, level + 1);
        }

        if (node.left != null) {
            rightSideViewUtil(node.left, map, level + 1);
        }
    }

}
