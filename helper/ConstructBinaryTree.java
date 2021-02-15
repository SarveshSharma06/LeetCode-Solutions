package leetcode.helper;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by sarvo on 10/14/15.
 */

/**
 * The following code creates a tree based on the input given for inorder and preorder sequence.
 * In order to test the constructed tree, we print the code in InOrder and PreOrder style.
 *
 *                1
 *           /        \
 *         2           3
 *       /   \       /   \
 *      4    5      7    8
 *                 /
 *                6
 **/

public class ConstructBinaryTree {

    static List<Integer> result = new ArrayList<>();

    public static void main(String[] args) {
        int[] inOrder = {4,2,5,1,6,7,3,8};
        int[] preOrder = {1,2,4,5,3,7,6,8};
        TreeNode treeNode = buildTree(preOrder, inOrder);
        inorderTraversal(treeNode);

        System.out.println("");
        preOrderTraversal(treeNode);

    }

    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        int preStart = 0;
        int preEnd = preorder.length-1;
        int inStart = 0;
        int inEnd = inorder.length-1;

        return construct(preorder, preStart, preEnd, inorder, inStart, inEnd);
    }

    public static TreeNode construct(int[] preOrder, int preStart, int preEnd, int[] inorder, int inStart, int inEnd){
        if(preStart>preEnd||inStart>inEnd){
            return null;
        }

        int val = preOrder[preStart];
        TreeNode p = new TreeNode(val);

        //find parent element index from inorder
        int k=0;
        for(int i=0; i<inorder.length; i++){
            if(val == inorder[i]){
                k=i;
                break;
            }
        }

        p.left = construct(preOrder, preStart+1, preStart+(k-inStart), inorder, inStart, k-1);
        p.right= construct(preOrder, preStart+(k-inStart)+1, preEnd, inorder, k+1 , inEnd);

        return p;
    }

    public static List<Integer> inorderTraversal(TreeNode root) {
        result.clear();
        if(root !=null){
            helper(root);
        }

        for(Integer value : result) {
            System.out.print("[" + value + "] ");
        }
        System.out.println("");

        return result;
    }

    public static void helper(TreeNode p){
        if(p.left!=null)
            helper(p.left);

        result.add(p.val);

        if(p.right!=null)
            helper(p.right);
    }

    public static List<Integer> preOrderTraversal(TreeNode root) {
        result.clear();
        if(root !=null){
            helperPreOrder(root);
        }

        for(Integer value : result) {
            System.out.print("[" + value + "] ");
        }
        System.out.println("");
        return result;
    }

    public static void helperPreOrder(TreeNode p){
        result.add(p.val);
        if(p.left!=null)
            helperPreOrder(p.left);

        if(p.right!=null)
            helperPreOrder(p.right);
    }
}
