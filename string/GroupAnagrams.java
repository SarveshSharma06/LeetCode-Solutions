package string;

import java.util.*;

/**
 * @author sarvo on 2/26/21.
 * <p>
 * Given an array of strings strs, group the anagrams together. You can return the answer in any order.
 * <p>
 * An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase, typically using all the original letters exactly once.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: strs = ["eat","tea","tan","ate","nat","bat"]
 * Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
 * Example 2:
 * <p>
 * Input: strs = [""]
 * Output: [[""]]
 * Example 3:
 * <p>
 * Input: strs = ["a"]
 * Output: [["a"]]
 */
public class GroupAnagrams {

    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        groupAnagrams(strs);
    }

    public static List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }
        List<List<String>> result = new ArrayList<>();
        List<String> res = new ArrayList<>();
        res.add(strs[0]);
        result.add(res);

        for (int i = 1; i < strs.length; i++) {
            boolean found = false;
            res = new ArrayList<>();
            for (List<String> r : result) {
                if (isAnagram(strs[i], r.get(0))) {
                    r.add(strs[i]);
                    found = true;
                    break;
                }
            }
            if (!found) {
                res.add(strs[i]);
                result.add(res);
            }
        }

        return result;
    }

    public static boolean isAnagram(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();

        Arrays.sort(c1);
        Arrays.sort(c2);

        for (int i = 0; i < c1.length; i++) {
            if (c1[i] != c2[i]) {
                return false;
            }
        }

        return true;
    }

    public List<List<String>> groupAnagramsAlt(String[] strs) {
        if (strs == null || strs.length == 0)
            return new ArrayList<>();

        HashMap<String, List<String>> canonToStrings = new HashMap<>();

        for (String word : strs) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String canon = new String(letters);

            List<String> canonWords = canonToStrings.getOrDefault(canon, new ArrayList<>());
            canonWords.add(word);
            canonToStrings.put(canon, canonWords);
        }

        return new ArrayList<>(canonToStrings.values());
    }
}
