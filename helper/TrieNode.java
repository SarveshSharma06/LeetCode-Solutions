package leetcode.helper;

import java.util.HashMap;

/**
 * @author sarvo on 10/18/15.
 */
public class TrieNode {
    char val;
    boolean isLeaf;
    HashMap<Character, TrieNode> children = new HashMap();

    public TrieNode() {
    }

    public TrieNode(char c) {
        this.val = c;
    }
}