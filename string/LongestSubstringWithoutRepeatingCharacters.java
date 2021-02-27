package string;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * @author sarvo on 2/26/21.
 *
 * Given a string s, find the length of the longest substring without repeating characters.
 *
 * Example 1:
 *
 * Input: s = "abcabcbb"
 * Output: 3
 * Explanation: The answer is "abc", with the length of 3.
 * Example 2:
 *
 * Input: s = "bbbbb"
 * Output: 1
 * Explanation: The answer is "b", with the length of 1.
 * Example 3:
 *
 * Input: s = "pwwkew"
 * Output: 3
 * Explanation: The answer is "wke", with the length of 3.
 * Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
 * Example 4:
 *
 * Input: s = ""
 * Output: 0
 */
public class LongestSubstringWithoutRepeatingCharacters {

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstringAlt("pwwkew"));
    }

    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        if (s.length() == 1) {
            return 1;
        }

        int maxLen = 0;

        // key: character, value: latest index
        Map<Character, Integer> charMap = new HashMap<>();
        int left = 0, right = 0;
        char [] chars = s.toCharArray();
        for (right = 0; right < chars.length; right++) {
            if (charMap.containsKey(chars[right])) {
                left = Math.max(charMap.get(chars[right]), left);
            }
            maxLen = Math.max(maxLen, right - left + 1);
            charMap.put(chars[right], right + 1);
        }

        return maxLen;
    }

    public static int lengthOfLongestSubstringAlt(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        if (s.length() == 1) {
            return 1;
        }

        int maxLen = 0;
        Set<Character> charSet = new HashSet<>();
        int left = 0, right = 0;
        char [] chars = s.toCharArray();
        while (left < chars.length && right < chars.length) {
            // try to extend the range [i, j]
            if (!charSet.contains(s.charAt(right))){
                charSet.add(s.charAt(right));
                right++;

                maxLen = Math.max(maxLen, right - left);
            }
            else {
                charSet.remove(s.charAt(left));
                left++;
            }
        }

        return maxLen;
    }
}
