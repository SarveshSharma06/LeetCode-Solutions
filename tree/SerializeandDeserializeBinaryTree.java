package tree;

import helper.TreeNode;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * @author sarvo on 3/9/21.
 */
public class SerializeandDeserializeBinaryTree {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        return recSerialize(root, "");
    }

    public String recSerialize(TreeNode node, String str) {
        if (node == null) {
            str = str + "null,";
        } else {
            str = str + node.val + ",";
            str = recSerialize(node.left, str);
            str = recSerialize(node.right, str);
        }

        return str;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        String[] arr = data.split(",");
        List<String> dataList = new LinkedList<>(Arrays.asList(arr));
        return recDeserialize(dataList);
    }

    public TreeNode recDeserialize(List<String> dataList) {
        if (dataList.get(0).equals("null")) {
            dataList.remove(0);
        }

        TreeNode node = new TreeNode(Integer.valueOf(dataList.get(0)));
        dataList.remove(0);
        node.left = recDeserialize(dataList);
        node.right = recDeserialize(dataList);

        return node;
    }
}
