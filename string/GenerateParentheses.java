package string;

import java.util.ArrayList;
import java.util.List;

/**
 * @author sarvo on 2/26/21.
 *
 * Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.
 *
 *
 *
 * Example 1:
 *
 * Input: n = 3
 * Output: ["((()))","(()())","(())()","()(())","()()()"]
 * Example 2:
 *
 * Input: n = 1
 * Output: ["()"]
 */
public class GenerateParentheses {

    public List<String> generateParenthesis(int n) {

        if (n == 0) {
            return new ArrayList<>();
        }

        List<String> result = new ArrayList<>();
        backtrackHelper(result, "", 0, 0, n);

        return result;
    }

    public void backtrackHelper(List<String> result, String currStr, int openCount, int closeCount, int n) {
        if (currStr.length() == n * 2) {
            result.add(currStr);
            return;
        }

        if (openCount < n) {
            backtrackHelper(result, currStr + "(", openCount + 1, closeCount, n);
        }

        if (closeCount < openCount) {
            backtrackHelper(result, currStr + ")", openCount, closeCount + 1, n);
        }
    }
}
