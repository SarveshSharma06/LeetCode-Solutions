package string;

/**
 * @author sarvo on 2/27/21.
 * <p>
 * Given a non-empty string s, you may delete at most one character. Judge whether you can make it a palindrome.
 * <p>
 * Example 1:
 * Input: "aba"
 * Output: True
 * Example 2:
 * Input: "abca"
 * Output: True
 * Explanation: You could delete the character 'c'.
 */
public class ValidPalindromeII {

    public static void main(String[] args) {
        System.out.println(validPalindrome("abcdeffedcbax"));
    }

    public static boolean validPalindrome(String s) {

        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {

                int j = s.length() - 1 - i;
                return isPalindromeRange(s, i + 1, j) || isPalindromeRange(s, i, j - 1);
            }
        }
        return true;
    }

    public static boolean isPalindromeRange(String s, int left, int right) {

        for (int k = left; k <= (right + left) / 2; k++) {
            if (s.charAt(k) != s.charAt(right - k + left)) {
                return false;
            }
        }
        return true;
    }
}
