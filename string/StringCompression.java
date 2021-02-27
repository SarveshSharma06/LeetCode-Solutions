package string;

/**
 * @author sarvo on 2/26/21.
 */
public class StringCompression {

    public static void main(String[] args) {
        char[] chars = {'a', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b'};
        System.out.println(compress(chars));
    }

    public static int compress(char[] chars) {
        if (chars == null || chars.length <= 1) {
            return chars.length;
        }

        int pos = 0, write = 0;
        for (int read = 0; read < chars.length; read++) {

            if (read + 1 == chars.length || chars[read + 1] != chars[read]) {
                chars[write] = chars[pos];
                write++;

                if (read > pos) {
                    for (char c : ("" + (read - pos + 1)).toCharArray()) {
                        chars[write] = c;
                        write++;
                    }
                }
                pos = read + 1;
            }
        }
        return write;
    }
}
