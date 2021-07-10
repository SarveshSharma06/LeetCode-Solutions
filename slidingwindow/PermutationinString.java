package slidingwindow;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author sarvo on 3/15/21.
 * <p>
 * Given two strings s1 and s2, write a function to return true if s2 contains the permutation of s1.
 * In other words, one of the first string's permutations is the substring of the second string.
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: s1 = "ab" s2 = "eidbaooo"
 * Output: True
 * Explanation: s2 contains one permutation of s1 ("ba").
 * Example 2:
 * <p>
 * Input:s1= "ab" s2 = "eidboaoo"
 * Output: False
 */
public class PermutationinString {

    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1map = new int[128];
        int[] s2map = new int[128];
        for (int i = 0; i < s1.length(); i++) {
            s1map[s1.charAt(i)]++;
            s2map[s2.charAt(i)]++;
        }

        for (int i = 0; i < s2.length() - s1.length(); i++) {
            if (matches(s1map, s2map)) {
                return true;
            }
            s2map[s2.charAt(i + s1.length())]++;
            s2map[s2.charAt(i)]--;
        }

        return matches(s1map, s2map);
    }

    public List<String> getAllInclusions(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return new ArrayList<>();
        }

        int[] s1map = new int[128];
        int[] s2map = new int[128];
        for (int i = 0; i < s1.length(); i++) {
            s1map[s1.charAt(i)]++;
            s2map[s2.charAt(i)]++;
        }

        List<String> result = new ArrayList<>();
        int i = 0;
        for (i = 0; i < s2.length() - s1.length(); i++) {
            if (matches(s1map, s2map)) {

            }
            s2map[s2.charAt(i + s1.length())]++;
            s2map[s2.charAt(i)]--;
        }

        if (matches(s1map, s2map)) {
            result.add(s2.substring(i, s1.length()));
        }

        return result;
    }

    public boolean matches(int[] s1map, int[] s2map) {
        for (int i = 98; i < 128; i++) {
            if (s1map[i] != s2map[i]) {
                return false;
            }
        }
        return true;
    }
}
