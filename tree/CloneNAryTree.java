package tree;

import java.util.ArrayList;
import java.util.List;

/**
 * @author sarvo on 3/9/21.
 */

class Node {
    public int val;
    public List<Node> children;

    public Node() {
    }

    public Node(int _val) {
        val = _val;
    }

    public Node(int val, List<Node> children) {
        this.val = val;
        this.children = children;
    }
}

public class CloneNAryTree {

    public Node cloneTree(Node root) {

        if (root == null) {
            return null;
        }

        return dfs(root);
    }

    public Node dfs(Node root) {
        Node newNode = new Node(root.val);
        List<Node> children = new ArrayList<>();

        if (root.children != null) {
            for (Node child : root.children) {
                Node newChild = dfs(child);
                children.add(newChild);
            }
            newNode.children = children;
        }

        return newNode;
    }
}
