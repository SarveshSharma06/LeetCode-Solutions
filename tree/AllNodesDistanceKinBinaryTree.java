package tree;

import helper.ConstructBinaryTree;
import helper.TreeNode;

import java.util.*;

/**
 * @author sarvo on 2/20/21.
 * <p>
 * We are given a binary tree (with root node root), a target node, and an integer value K.
 * <p>
 * Return a list of the values of all nodes that have a distance K from the target node.  The answer can be returned in any order.
 * <p>
 * Example 1:
 * <p>
 * Input: root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, K = 2
 * <p>
 * Output: [7,4,1]
 * <p>
 * Explanation:
 * The nodes that are a distance 2 from the target node (with value 5)
 * have values 7, 4, and 1.
 * <p>
 * <p>
 * <p>
 * Note that the inputs "root" and "target" are actually TreeNodes.
 * The descriptions of the inputs above are just serializations of these objects.
 */
public class AllNodesDistanceKinBinaryTree {

    Map<TreeNode, TreeNode> parent = new HashMap<>();

    public List<Integer> distanceK(TreeNode root, TreeNode target, int K) {

        // populate parent map for every node starting with root, root parent will be null.
        dfs(root, null);

        // add null and target to the queue.
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(null);
        queue.add(target);

        // as null and target are added to the queue, both are marked as seen.
        Set<TreeNode> seen = new HashSet<>();
        seen.add(null);
        seen.add(target);

        int dist = 0;
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            if (node == null) {
                if (dist == K) {
                    List<Integer> ans = new ArrayList<>();
                    for (TreeNode n : queue) {
                        ans.add(n.val);
                    }
                    return ans;
                }
                // after every distance processing and if distance is not yet matched,
                // add null so we can add more nodes to seen and queue. also increment dist.
                queue.add(null);
                dist++;
            } else {
                /**
                 * here we add nodes to seen and queue which will also define the distance for them, starting with dist = 1.
                 */

                // add left to seen and queue
                if (!seen.contains(node.left)) {
                    seen.add(node.left);
                    queue.add(node.left);
                }
                // add right node to seen and queue
                if (!seen.contains(node.right)) {
                    seen.add(node.right);
                    queue.add(node.right);
                }
                // add parent node to seen and queue
                TreeNode par = parent.get(node);
                if (!seen.contains(par)) {
                    seen.add(par);
                    queue.add(par);
                }
            }
        }

        return new ArrayList<>();
    }

    public void dfs(TreeNode node, TreeNode par) {
        if (node != null) {
            parent.put(node, par);
            dfs(node.left, node);
            dfs(node.right, node);
        }
    }

}
