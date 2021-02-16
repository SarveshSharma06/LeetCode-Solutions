package slidingwindow;

/**
 * @author sarvo on 2/15/21.
 *
 * Given two strings s and t, return the minimum window in s which will contain all the characters in t.
 * If there is no such window in s that covers all characters in t, return the empty string "".
 *
 * Note that If there is such a window, it is guaranteed that there will always be only one unique minimum window in s.
 * Example 1:
 *
 * Input: s = "ADOBECODEBANC", t = "ABC"
 * Output: "BANC"
 * Example 2:
 *
 * Input: s = "a", t = "a"
 * Output: "a"
 */
public class MinimumWindowSubstring {

    public static void main(String[] args) {
        System.out.println(minWindow("XADOBECODEBANC", "ABC"));
    }

    public static String minWindow(String str, String toFind) {
        if (str == null || toFind == null || str.length() < toFind.length()) {
            return "";
        }
        if (str.contains(toFind)) {
            return toFind;
        }

        // default all char values to 0
        int[] map = new int[128];
        // set characters to number of times it occur in toFind.
        for (char c : toFind.toCharArray()) {
            map[c]++;
        }

        int foundLen = 0, minLen = Integer.MAX_VALUE, minStart = -1, minEnd = -1;
        int left = 0, right;

        for (right = 0; right < str.length(); right++) {
            // any character value > 0, means its found in present window
            if (map[str.charAt(right)] > 0) {
                // increment foundLen each time a character is found.
                foundLen++;
            }

            // decrease count for every character in str
            map[str.charAt(right)]--;

            // if foundLen == toFind.length() means found all characters in toFind in present window.
            if (foundLen == toFind.length()) {
                // remove all useless characters
                while (left < right && map[str.charAt(left)] < 0) {
                    // every time increment count in map for character moving out of the window.
                    // increment every char back to 0
                    map[str.charAt(left)]++;
                    // reduce window to remove useless characters
                    left++;
                }

                if (minLen > right - left + 1) {
                    minLen = right - left + 1;

                    // left is pointing to 1st matching character
                    minStart = left;
                    minEnd = right + 1;
                }

                // every time increment count in map for character moving out of the window.
                map[str.charAt(left)]++;
                left++;
                // as we increment left, foundLen will reduce.
                foundLen--;
            }
        }

        return minStart == -1 ? "" : str.substring(minStart, minEnd);
    }
}
