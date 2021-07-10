package practice;

import java.util.HashSet;
import java.util.Set;

/**
 * @author sarvo on 3/5/21.
 * <p>
 * https://www.techiedelight.com/find-interleavings-of-given-strings/
 */
public class InterleavingStrings {

    // Function to find all interleaving of string `X` and `Y`
    public static void findInterleavings(String curr, String str1, String str2, Set<String> result) {
        // insert `curr` into the set if the end of both strings is reached
        if (str1.length() == 0 && str2.length() == 0) {
            result.add(curr);
            return;
        }

        // if the string `X` is not empty, append its first character in the
        // result and recur for the remaining substring

        if (str1.length() > 0) {
            findInterleavings(curr + str1.charAt(0), str1.substring(1), str2, result);
        }

        // if the string `Y` is not empty, append its first character in the
        // result and recur for the remaining substring

        if (str2.length() > 0) {
            findInterleavings(curr + str2.charAt(0), str1, str2.substring(1), result);
        }
    }

    public static void main(String[] args) {
        String X = "ABC";
        String Y = "ACB";

        // use set to handle duplicates
        Set<String> result = new HashSet<>();
        findInterleavings("", X, Y, result);

        System.out.println(result);
    }
}
