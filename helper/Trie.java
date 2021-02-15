package leetcode.helper;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/**
 * @author sarvo on 10/18/15.
 */
public class Trie {
    TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {
        HashMap<Character, TrieNode> children = root.children;

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);

            TrieNode t;
            if (children.containsKey(c)) {
                t = children.get(c);
            } else {
                t = new TrieNode(c);
                children.put(c, t);
            }

            children = t.children;

            //set leaf node
            if (i == word.length() - 1)
                t.isLeaf = true;
        }
    }

    public String longestPrefix() {
        StringBuilder prefix = new StringBuilder();
        TrieNode node = root;
        while (node != null && node.children.keySet().size() == 1 && !node.isLeaf) {
            Set set = node.children.keySet();
            for (Iterator itr = set.iterator(); itr.hasNext(); ) {
                node = node.children.get(itr.next());
            }
            prefix.append(node.val);
        }

        return prefix.toString();
    }

    public boolean search(String word) {
        TrieNode node = searchPrefix(word);
        return node != null && node.isLeaf;
    }

    public TrieNode searchPrefix(String word) {
        TrieNode node = root;

        for (Character c : word.toCharArray()) {
            if (node.children.containsKey(c)) {
                node = node.children.get(c);
            } else {
                return null;
            }
        }

        return node;
    }
}
