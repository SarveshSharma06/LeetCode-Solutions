package slidingwindow;

import java.util.HashSet;
import java.util.Set;

/**
 * @author sarvo on 2/15/21.
 * <p>
 * Given a string S, return the number of substrings of length K with no repeated characters.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: S = "havefunonleetcode", K = 5
 * Output: 6
 * Explanation:
 * There are 6 substrings they are : 'havef','avefu','vefun','efuno','etcod','tcode'.
 * Example 2:
 * <p>
 * Input: S = "home", K = 5
 * Output: 0
 * Explanation:
 * Notice K can be larger than the length of S. In this case is not possible to find any substring.
 */
public class FindKLengthSubstringsWithNoRepeatedCharacters {

    public static void main(String[] args) {
        String input = "havefunonleetcode";
        System.out.println(numKLenSubstrNoRepeats(input, 5));
    }

    public static int numKLenSubstrNoRepeats(String S, int K) {

        if (S == null || S.length() < K) {
            return 0;
        }

        int count = 0;
        int windowSize = 0;
        Set<Character> characterSet = new HashSet<>();

        for (int left = 0, right = 0; right < S.length(); right++) {
            windowSize++;
            char c = S.charAt(right);

            // while character is present in Set OR windowSize is greater than window size, keep reducing elements at left of window and reduce length
            while (characterSet.contains(c) || windowSize > K) {
                windowSize--;
                characterSet.remove(S.charAt(left));
                left++;
            }

            // add to set and check windowSize
            characterSet.add(c);
            if (windowSize == K) {
                count++;
            }
        }

        return count;
    }
}
