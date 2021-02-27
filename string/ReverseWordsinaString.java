package string;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;
import java.util.Stack;

/**
 * @author sarvo on 2/27/21.
 */
public class ReverseWordsinaString {

    public String reverseWords(String s) {
        if (s == null || s.length() == 0) {
            return s;
        }

        String[] strArr = s.split(" ");
        StringBuilder sb = new StringBuilder();

        for (int i = strArr.length - 1; i >= 0; i--) {
            if (!strArr[i].isEmpty()) {
                sb.append(strArr[i]).append(" ");
            }
        }

        return sb.toString().trim();
    }

    public String reverseWordsDequeue(String s) {
        if (s == null || s.length() == 0) {
            return s;
        }

        int left = 0, right = s.length() - 1;

        while (left <= right && s.charAt(left) == ' ') {
            left++;
        }

        while (right >= left && s.charAt(right) == ' ') {
            right--;
        }

        Deque<String> deque = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();

        while (left <= right) {
            char c = s.charAt(left);

            if ((sb.length() != 0) && c == ' ') {
                deque.push(sb.toString());
                sb.setLength(0);
            } else if (c != ' ') {
                sb.append(c);
            }

            left++;
        }
        deque.push(sb.toString());

        return String.join(" ", deque);
    }
}
