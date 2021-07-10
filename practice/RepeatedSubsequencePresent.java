package practice;

import java.util.HashMap;
import java.util.Map;

/**
 * @author sarvo on 3/4/21.
 * <p>
 * https://www.techiedelight.com/check-repeated-subsequence-present-string-not/
 * <p>
 * Given a string, check if a repeated subsequence is present in it or not. The repeated subsequence should have a length of 2 or more.
 * <p>
 * String XYBAXB has XB(XBXB) as a repeated subsequence
 * String XBXAXB has XX(XXX) as a repeated subsequence
 * String ABCA doesn’t have any repeated subsequence
 * String XYBYAXBY has XB(XBXB), XY(XYXY), YY(YYY), YB(YBYB), and YBY(YBYBY) as repeated subsequences.
 * <p>
 * The idea is simple. If we discard all non-repeating elements from the string (having frequency of 1),
 * and the resulting string is non-palindrome, then the string contains a repeated subsequence.
 * If the resulting string is a palindrome and doesn’t have any character with frequency three or more, the string cannot have a repeated subsequence.
 */
public class RepeatedSubsequencePresent {

    public static void main(String[] args) {
        String str = "XYBYAXB";        // `XB` is repeated subsequence
        if (hasRepeatedSubsequence(str)) {
            System.out.println("Repeated subsequence is present");
        } else {
            System.out.println("No repeated subsequence is present");
        }
    }

    public static boolean hasRepeatedSubsequence(String str) {

        Map<Character, Integer> freq = new HashMap<>();

        for (char c : str.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);

            if (freq.get(c) >= 3) {
                return true;
            }
        }

        StringBuilder sb = new StringBuilder();

        // consider all repeated elements (frequency 2 or more)
        // and discard all non-repeating elements (frequency 1)
        for (char c : str.toCharArray()) {
            if (freq.get(c) >= 2) {
                sb.append(c);
            }
        }

        // return false if `sb` is a palindrome
        return !isPalindrome(sb.toString(), 0, sb.length() - 1);
    }

    // Recursive function to check if `str[low…high]` is a palindrome or not
    public static boolean isPalindrome(String str, int low, int high) {
        // base case
        if (low >= high) {
            return true;
        }

        return (str.charAt(low) == str.charAt(high)) &&
                isPalindrome(str, low + 1, high - 1);
    }
}
