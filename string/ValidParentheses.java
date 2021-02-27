package string;

import java.util.Stack;

/**
 * @author sarvo on 2/26/21.
 */
public class ValidParentheses {

    public boolean isValid(String s) {

        if (s == null || s.length() <= 1) {
            return false;
        }

        Stack<Character> stack = new Stack<>();
        char[] chars = s.toCharArray();

        for (char c : chars) {
            if (c == '{' || c == '[' || c == '(') {
                stack.push(c);
            } else if (c == '}' && (stack.isEmpty() || stack.pop() != '{')) {
                return false;
            } else if (c == ']' && (stack.isEmpty() || stack.pop() != '[')) {
                return false;
            } else if (c == ')' && (stack.isEmpty() || stack.pop() != '(')) {
                return false;
            }
        }

        return stack.isEmpty();
    }
}
