package slidingwindow;

import java.util.*;

/**
 * @author sarvo on 2/15/21.
 * <p>
 * Given a string s and an integer k, return the length of the longest substring of s such that the frequency of each character in this substring is greater than or equal to k.
 * Example 1:
 * <p>
 * Input: s = "aaabb", k = 3
 * Output: 3
 * Explanation: The longest substring is "aaa", as 'a' is repeated 3 times.
 * Example 2:
 * <p>
 * Input: s = "ababbc", k = 2
 * Output: 5
 * Explanation: The longest substring is "ababb", as 'a' is repeated 2 times and 'b' is repeated 3 times.
 */
public class LongestSubstringWithAtLeastKRepeatingCharacters {

    public static void main(String[] args) {
        System.out.println(longestSubstring("bbaaacbd", 3));
    }

    public static int longestSubstring(String s, int k) {
        return longestSubstringUtil(s, 0, s.length(), k);
    }

    public static int longestSubstringUtil(String s, int left, int right, int k) {
        if (right < k) {
            return 0;
        }

        int[] countMap = new int[26];
        // update the countMap with the count of each character
        for (int i = left; i < right; i++) {
            countMap[s.charAt(i) - 'a']++;
        }

        for (int idx = left; idx < right; idx++) {
            if (countMap[s.charAt(idx) - 'a'] >= k) {
                continue;
            }

            int idxNext = idx + 1;
            while (idxNext < right && countMap[s.charAt(idxNext) - 'a'] < k) {
                idxNext++;
            }

            return Math.max(longestSubstringUtil(s, left, idx, k),
                    longestSubstringUtil(s, idxNext, right, k));
        }
        return (right - left);
    }
}
