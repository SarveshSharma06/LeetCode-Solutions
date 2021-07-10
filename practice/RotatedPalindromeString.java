package practice;

/**
 * @author sarvo on 3/4/21.
 * <p>
 * https://www.techiedelight.com/check-given-string-rotated-palindrome-not/
 * <p>
 * The problem is similar to finding the Longest Palindromic Substring problem. Let the given string be S of length n.
 * The idea is to concatenate the string with itself, i.e., (S = S + S), and find a palindromic substring of length n in the modified string (S + S).
 * <p>
 * If a palindromic substring of length n exists in the modified string, return true; otherwise, return false.
 */
public class RotatedPalindromeString {

    public static void main(String[] args) {
        System.out.println(isRotatedPalindrome("ABCCBA"));
    }

    public static boolean isRotatedPalindrome(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }

        if (str.length() == 1) {
            return true;
        }

        // concat string to itself
        int len = str.length();
        str = str.concat(str);

        for (int i = 0; i < str.length(); i++) {
            String temp = getPalString(str, i, i);
            if (temp.length() == len) {
                return true;
            }

            temp = getPalString(str, i, i + 1);
            if (temp.length() == len) {
                return true;
            }
        }

        return false;
    }

    public static String getPalString(String str, int begin, int end) {
        while (begin >= 0 && end < str.length() && str.charAt(begin) == str.charAt(end)) {
            begin--;
            end++;
        }

        return str.substring(begin + 1, end);
    }
}
