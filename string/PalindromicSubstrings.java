package string;

/**
 * @author sarvo on 2/27/21.
 * <p>
 * Given a string, your task is to count how many palindromic substrings in this string.
 * <p>
 * The substrings with different start indexes or end indexes are counted as different substrings even they consist of same characters.
 * <p>
 * Example 1:
 * <p>
 * Input: "abc"
 * Output: 3
 * Explanation: Three palindromic strings: "a", "b", "c".
 * <p>
 * <p>
 * Example 2:
 * <p>
 * Input: "aaa"
 * Output: 6
 * Explanation: Six palindromic strings: "a", "a", "a", "aa", "aa", "aaa".
 */
public class PalindromicSubstrings {

    public int countSubstrings(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        int res = 0;
        for (int i = 0; i < s.length(); i++) {
            res = res + expandAroundCenter(s, i, i);
            res = res + expandAroundCenter(s, i, i + 1);
        }

        return res;
    }

    public int expandAroundCenter(String str, int start, int end) {
        int res = 0;

        while (start >= 0 && end < str.length()) {
            if (str.charAt(start) != str.charAt(end)) {
                break;
            }

            start--;
            end++;

            res++;
        }

        return res;
    }
}
