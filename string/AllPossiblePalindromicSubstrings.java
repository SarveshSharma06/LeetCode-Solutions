package string;

import java.util.HashSet;
import java.util.Set;

/**
 * @author sarvo on 3/4/21.
 */
public class AllPossiblePalindromicSubstrings {

    public static void main(String[] args) {
        System.out.println(allPalindromicSubstrings("google").toString());
    }

    public static Set<String> allPalindromicSubstrings(String str) {
        if (str == null || str.length() == 0) {
            return new HashSet<>();
        }

        Set<String> set = new HashSet<>();

        for (int i = 0; i < str.length(); i++) {
            getPalindromeString(str, i, i, set);
            getPalindromeString(str, i, i + 1, set);
        }

        return set;
    }

    public static void getPalindromeString(String s, int begin, int end, Set<String> set) {
        while (begin >= 0 && end < s.length() && s.charAt(begin) == s.charAt(end)) {

            set.add(s.substring(begin, end + 1));

            begin--;
            end++;
        }
    }
}
