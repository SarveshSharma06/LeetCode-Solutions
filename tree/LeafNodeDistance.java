package tree;

import helper.TreeNode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author sarvo on 2/20/21.
 */
public class LeafNodeDistance {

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

        int dist = 2;
        leafNodeDistance(root, dist);
    }

    // Function to check if a given node is a leaf node or not
    public static boolean isLeaf(TreeNode node) {
        return (node.left == null && node.right == null);
    }

    // Recursive function to find all nodes at a given distance from leaf nodes
    public static void leafNodeDistance(TreeNode node, List<TreeNode> path,
                                        Set<TreeNode> set, int dist) {
        // base case: empty tree
        if (node == null) {
            return;
        }

        // if a leaf node is found, insert the node at a distance `dist` from the
        // leaf node into the set
        if (isLeaf(node) && path.size() >= dist) {
            set.add(path.get(path.size() - dist));
            return;
        }

        // include the current node in the current path
        path.add(node);

        // recur for the left and right subtree
        leafNodeDistance(node.left, path, set, dist);
        leafNodeDistance(node.right, path, set, dist);

        // remove the current node from the current path
        path.remove(node);
    }

    // Find all distinct nodes at a given distance from leaf nodes
    public static void leafNodeDistance(TreeNode node, int dist) {
        // list to store root-to-leaf rootToLeafPath
        List<TreeNode> rootToLeafPath = new ArrayList<>();

        // create an empty set to store distinct nodes at a given
        // distance from leaf nodes
        Set<TreeNode> set = new HashSet<>();

        // find all nodes
        leafNodeDistance(node, rootToLeafPath, set, dist);

        // print output
        for (TreeNode e : set) {
            System.out.print(e.val + " ");
        }
    }

}
