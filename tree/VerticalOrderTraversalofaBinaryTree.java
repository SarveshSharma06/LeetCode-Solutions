package tree;

import helper.TreeNode;

import java.util.*;

/**
 * @author sarvo on 3/10/21.
 */
public class VerticalOrderTraversalofaBinaryTree {

    private PriorityQueue<int[]> pq;

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        pq = new PriorityQueue<>((e1, e2) -> {
            // 0: column, 1: row: 2: value
            for (int i = 0; i < e1.length; i++) {
                if (e1[i] != e2[i]) {
                    return e1[i] - e2[i];
                }
            }
            return 0;
        });

        dfs(root, 0, 0);

        List<List<Integer>> result = new ArrayList<>();
        int currCol = Integer.MIN_VALUE;

        while (!pq.isEmpty()) {
            int[] entry = pq.poll();

            if (entry[0] != currCol) {
                currCol = entry[0];
                result.add(new ArrayList<>());
            }

            result.get(result.size() - 1).add(entry[2]);
        }

        return result;
    }

    public void dfs(TreeNode node, int row, int col) {
        if (node == null) {
            return;
        }

        pq.add(new int[]{col, row, node.val});

        dfs(node.left, row + 1, col - 1);
        dfs(node.right, row + 1, col + 1);
    }
}
