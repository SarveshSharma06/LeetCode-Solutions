package slidingwindow;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * @author sarvo on 2/15/21.
 *
 * Given a string s and an integer k, return the length of the longest substring of s that contains at most k distinct characters.
 *
 * Example 1:
 *
 * Input: s = "eceba", k = 2
 * Output: 3
 * Explanation: The substring is "ece" with length 3.
 * Example 2:
 *
 * Input: s = "aa", k = 1
 * Output: 2
 * Explanation: The substring is "aa" with length 2.
 */
public class LongestSubstringWithAtMostKDistinctCharacters {

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstringKDistinct("eceba", 2));
    }

    public static int lengthOfLongestSubstringKDistinct(String s, int k) {
        int len = s.length();
        if (len * k == 0) {
            return 0;
        }

        int maxLen = 1;

        // key: letter, value: right most position
        Map<Character, Integer> rightMostPos = new HashMap<>();

        int left = 0, right = 0;

        while (right < len) {
            char c = s.charAt(right);
            rightMostPos.put(c, right);

            right++;

            // if Map size exceeds 'k', remove the entry from map with smallest rightMost position.
            if (rightMostPos.size() == k + 1) {
                int lowestIdx = Collections.min(rightMostPos.values());
                rightMostPos.remove(s.charAt(lowestIdx));
                left = lowestIdx + 1;
            }

            maxLen = Math.max(maxLen, right - left);
        }

        return maxLen;
    }
}
