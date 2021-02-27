package string;

/**
 * @author sarvo on 2/27/21.
 */
public class ReverseString {

    public void reverseString(char[] s) {
        int begin = 0;
        int end = s.length - 1;

        while (begin < end) {
            char c = s[begin];
            s[begin] = s[end];
            s[end] = c;

            begin++;
            end--;
        }
    }
}
