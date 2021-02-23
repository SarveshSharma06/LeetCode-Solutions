package string;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * @author sarvo on 2/21/21.
 *
 * A string S of lowercase English letters is given. We want to partition this string into as many parts
 * as possible so that each letter appears in at most one part, and return a list of integers representing the size of these parts.
 *
 * Example 1:
 *
 * Input: S = "ababcbacadefegdehijhklij"
 * Output: [9,7,8]
 * Explanation:
 * The partition is "ababcbaca", "defegde", "hijhklij".
 * This is a partition so that each letter appears in at most one part.
 * A partition like "ababcbacadefegde", "hijhklij" is incorrect, because it splits S into less parts.
 */
public class PartitionLabels {
    public static void main(String[] args) {
        System.out.println(partitionLabels("ababcbacadefegdehijhklij").toString());
    }

    public static List<Integer> partitionLabels(String str) {
        if (str == null || str.length() == 0) {
            return new ArrayList<>();
        }

        List<Integer> result = new LinkedList<>();
        char [] chars = str.toCharArray();
        int [] lastIdx = new int[128];

        // store last index of each character.
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            lastIdx[c] = i;
        }

        int left = 0, right = 0, index = 0;
        while (index < chars.length) {
            char currChar = chars[index];
            right = Math.max(right, lastIdx[currChar]);

            if (right == index) {
                int size = right - left + 1;
                result.add(size);

                right++;
                left = right;
            }
            index++;
        }

        return result;
    }
}
